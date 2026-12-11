package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
public abstract class pq {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        by2 by2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                by2Var = new ay2(clipData, 3);
            } else {
                cy2 cy2Var = new cy2();
                cy2Var.b = clipData;
                cy2Var.c = (byte) 3;
                by2Var = cy2Var;
            }
            qpc.j(textView, by2Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        by2 by2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            by2Var = new ay2(clipData, 3);
        } else {
            cy2 cy2Var = new cy2();
            cy2Var.b = clipData;
            cy2Var.c = (byte) 3;
            by2Var = cy2Var;
        }
        qpc.j(view, by2Var.build());
        return true;
    }
}
