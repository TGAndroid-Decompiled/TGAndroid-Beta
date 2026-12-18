package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
public abstract class rq {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        tz2 tz2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                tz2Var = new sz2(clipData, 3);
            } else {
                uz2 uz2Var = new uz2();
                uz2Var.b = clipData;
                uz2Var.c = (byte) 3;
                tz2Var = uz2Var;
            }
            c2d.j(textView, tz2Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        tz2 tz2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            tz2Var = new sz2(clipData, 3);
        } else {
            uz2 uz2Var = new uz2();
            uz2Var.b = clipData;
            uz2Var.c = (byte) 3;
            tz2Var = uz2Var;
        }
        c2d.j(view, tz2Var.build());
        return true;
    }
}
