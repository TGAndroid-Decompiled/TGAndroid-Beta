package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
public abstract class qp {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        gw2 gw2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                gw2Var = new fw2(clipData, 3);
            } else {
                hw2 hw2Var = new hw2();
                hw2Var.b = clipData;
                hw2Var.c = (byte) 3;
                gw2Var = hw2Var;
            }
            zjc.j(textView, gw2Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        gw2 gw2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            gw2Var = new fw2(clipData, 3);
        } else {
            hw2 hw2Var = new hw2();
            hw2Var.b = clipData;
            hw2Var.c = (byte) 3;
            gw2Var = hw2Var;
        }
        zjc.j(view, gw2Var.build());
        return true;
    }
}
