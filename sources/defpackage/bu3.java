package defpackage;

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Field;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class bu3 extends ActionMode.Callback2 {
    public final byte a;
    public final ActionMode.Callback b;
    public final Object c;

    public bu3(EditTextBoldCursor editTextBoldCursor, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = editTextBoldCursor;
        this.b = callback;
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        byte b = this.a;
        ActionMode.Callback callback = this.b;
        switch (b) {
            case 0:
                return callback.onActionItemClicked(actionMode, menuItem);
            case 1:
                return ((eu3) this.c).onActionItemClicked(actionMode, menuItem);
            default:
                ((eu3) callback).onActionItemClicked(actionMode, menuItem);
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        byte b = this.a;
        ActionMode.Callback callback = this.b;
        switch (b) {
            case 0:
                return callback.onCreateActionMode(actionMode, menu);
            case 1:
                return ((eu3) this.c).onCreateActionMode(actionMode, menu);
            default:
                ((eu3) callback).onCreateActionMode(actionMode, menu);
                return true;
        }
    }

    @Override
    public final void onDestroyActionMode(ActionMode actionMode) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                this.b.onDestroyActionMode(actionMode);
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                Field field = EditTextBoldCursor.F1;
                editTextBoldCursor.m();
                editTextBoldCursor.Z0 = null;
                return;
            case 1:
                ((eu3) obj).onDestroyActionMode(actionMode);
                return;
            default:
                return;
        }
    }

    @Override
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        int i;
        byte b = this.a;
        ActionMode.Callback callback = this.b;
        switch (b) {
            case 0:
                if (callback instanceof ActionMode.Callback2) {
                    ((ActionMode.Callback2) callback).onGetContentRect(actionMode, view, rect);
                    return;
                } else {
                    super.onGetContentRect(actionMode, view, rect);
                    return;
                }
            case 1:
                if (callback instanceof ActionMode.Callback2) {
                    ((ActionMode.Callback2) callback).onGetContentRect(actionMode, view, rect);
                    return;
                } else {
                    super.onGetContentRect(actionMode, view, rect);
                    return;
                }
            default:
                cpb cpbVar = (cpb) this.c;
                if (cpbVar.w()) {
                    cpbVar.N();
                    int[] k = cpbVar.k();
                    int i2 = 1;
                    if (cpbVar.W != null) {
                        int[] A = cpbVar.A(cpbVar.u);
                        i = A[0] + cpbVar.a;
                        int M = (((-cpbVar.l()) / 2) + ((A[1] + cpbVar.b) + k[1])) - gl.M(4.0f);
                        if (M >= 1) {
                            i2 = M;
                        }
                    } else {
                        i = 0;
                    }
                    int width = cpbVar.F.getWidth();
                    cpbVar.M();
                    if (cpbVar.W != null) {
                        width = cpbVar.A(cpbVar.v)[0] + cpbVar.a;
                    }
                    rect.set(Math.min(i, width), i2, Math.max(i, width), i2 + 1);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        byte b = this.a;
        ActionMode.Callback callback = this.b;
        switch (b) {
            case 0:
                return callback.onPrepareActionMode(actionMode, menu);
            case 1:
                return ((ActionMode.Callback) ((eu3) this.c).b).onPrepareActionMode(actionMode, menu);
            default:
                ((eu3) callback).onPrepareActionMode(actionMode, menu);
                return true;
        }
    }

    public bu3(Object obj, ActionMode.Callback callback, byte b) {
        this.a = b;
        this.c = obj;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
