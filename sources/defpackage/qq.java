package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
public abstract class qq {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        ky2 ky2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                ky2Var = new jy2(clipData, 3);
            } else {
                ly2 ly2Var = new ly2();
                ly2Var.b = clipData;
                ly2Var.c = (byte) 3;
                ky2Var = ly2Var;
            }
            cvc.j(textView, ky2Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        ky2 ky2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            ky2Var = new jy2(clipData, 3);
        } else {
            ly2 ly2Var = new ly2();
            ly2Var.b = clipData;
            ly2Var.c = (byte) 3;
            ky2Var = ly2Var;
        }
        cvc.j(view, ky2Var.build());
        return true;
    }
}
