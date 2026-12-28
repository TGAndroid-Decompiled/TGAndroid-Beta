package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class p00 extends nx3 {
    public final byte i2;
    public final Object j2;

    public p00(Context context, wie wieVar, Drawable drawable) {
        super(context, wieVar);
        this.i2 = (byte) 0;
        this.j2 = drawable;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.i2) {
            case 0:
                super.dispatchDraw(canvas);
                Drawable drawable = (Drawable) this.j2;
                drawable.setBounds(0, nm.M(8.0f), nm.M(20.0f), nm.M(28.0f));
                drawable.draw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final int e() {
        switch (this.i2) {
            case 1:
            case 2:
                return 3;
            default:
                return super.e();
        }
    }

    @Override
    public final void invalidate() {
        switch (this.i2) {
            case 3:
                if (!ep5.b) {
                    super.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        switch (this.i2) {
            case 1:
                InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
                editorInfo.imeOptions &= -1073741825;
                return onCreateInputConnection;
            case 2:
                InputConnection onCreateInputConnection2 = super.onCreateInputConnection(editorInfo);
                if (((lq8) this.j2).s) {
                    editorInfo.imeOptions &= -1073741825;
                }
                return onCreateInputConnection2;
            default:
                return super.onCreateInputConnection(editorInfo);
        }
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.i2;
        Object obj = this.j2;
        switch (b) {
            case 2:
                super.onFocusChanged(z, i, rect);
                ((lq8) obj).j(z);
                return;
            case 3:
                if (z) {
                    ((n8a) obj).J.o();
                    nm.i3(new j9a(this, (byte) 0), 200L);
                }
                super.onFocusChanged(z, i, rect);
                return;
            default:
                super.onFocusChanged(z, i, rect);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.i2) {
            case 1:
                super.onSizeChanged(i, i2, i3, i4);
                postOnAnimation(new yp1(this, (byte) 1));
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        ClipData primaryClip;
        switch (this.i2) {
            case 2:
                if (i == 16908322 && (primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip()) != null && primaryClip.getItemCount() == 1 && nm.t(primaryClip.getItemAt(0).getText(), "\n") > 0) {
                    CharSequence text = primaryClip.getItemAt(0).getText();
                    ArrayList arrayList = new ArrayList();
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < text.length(); i2++) {
                        char charAt = text.charAt(i2);
                        if (charAt == '\n') {
                            arrayList.add(sb.toString());
                            sb.setLength(0);
                        } else {
                            sb.append(charAt);
                        }
                    }
                    if (!TextUtils.isEmpty(sb)) {
                        arrayList.add(sb);
                    }
                    if (((lq8) this.j2).m(arrayList)) {
                        return true;
                    }
                }
                return super.onTextContextMenuItem(i);
            default:
                return super.onTextContextMenuItem(i);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.i2;
        Object obj = this.j2;
        switch (b) {
            case 2:
                if (!isEnabled()) {
                    return false;
                }
                if (motionEvent.getAction() == 1) {
                    ((lq8) obj).l(this);
                }
                return super.onTouchEvent(motionEvent);
            case 3:
                if (motionEvent.getAction() == 1 && ((n8a) obj).J.s()) {
                    nm.i3(new j9a(this, (byte) 1), 200L);
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final ActionMode startActionMode(ActionMode.Callback callback, int i) {
        switch (this.i2) {
            case 2:
                ActionMode startActionMode = super.startActionMode(callback, i);
                ((lq8) this.j2).h(this, startActionMode);
                return startActionMode;
            default:
                return super.startActionMode(callback, i);
        }
    }

    public p00(FrameLayout frameLayout, Context context, wie wieVar, byte b) {
        super(context, wieVar);
        this.i2 = b;
        this.j2 = frameLayout;
    }

    @Override
    public final ActionMode startActionMode(ActionMode.Callback callback) {
        switch (this.i2) {
            case 2:
                ActionMode startActionMode = super.startActionMode(callback);
                ((lq8) this.j2).h(this, startActionMode);
                return startActionMode;
            default:
                return super.startActionMode(callback);
        }
    }
}
