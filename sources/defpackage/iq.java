package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
public abstract class iq {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        zx2 zx2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                zx2Var = new yx2(clipData, 3);
            } else {
                ay2 ay2Var = new ay2();
                ay2Var.b = clipData;
                ay2Var.c = (byte) 3;
                zx2Var = ay2Var;
            }
            gpc.j(textView, zx2Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        zx2 zx2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            zx2Var = new yx2(clipData, 3);
        } else {
            ay2 ay2Var = new ay2();
            ay2Var.b = clipData;
            ay2Var.c = (byte) 3;
            zx2Var = ay2Var;
        }
        gpc.j(view, zx2Var.build());
        return true;
    }
}
