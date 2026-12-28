package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
public abstract class cr {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        tx2 tx2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                tx2Var = new sx2(clipData, 3);
            } else {
                ux2 ux2Var = new ux2();
                ux2Var.b = clipData;
                ux2Var.c = (byte) 3;
                tx2Var = ux2Var;
            }
            fef.j(textView, tx2Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        tx2 tx2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            tx2Var = new sx2(clipData, 3);
        } else {
            ux2 ux2Var = new ux2();
            ux2Var.b = clipData;
            ux2Var.c = (byte) 3;
            tx2Var = ux2Var;
        }
        fef.j(view, tx2Var.build());
        return true;
    }
}
