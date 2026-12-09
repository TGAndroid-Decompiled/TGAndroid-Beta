package defpackage;

import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.MotionEvent;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;
public abstract class nm2 extends EditTextBoldCursor {
    public static final nua e2;
    public static final nua f2;
    public static final nua g2;
    public static final nua h2;
    public float N1;
    public float O1;
    public float P1;
    public float Q1;
    public fya R1;
    public fya S1;
    public fya T1;
    public fya U1;
    public boolean V1;
    public float W1;
    public float X1;
    public boolean Y1;
    public Bitmap Z1;
    public Canvas a2;
    public ValueAnimator b2;
    public ValueAnimator c2;
    public boolean d2;

    static {
        nua nuaVar = new nua(new t32((byte) 17), new t32((byte) 18));
        nuaVar.c = 100.0f;
        e2 = nuaVar;
        nua nuaVar2 = new nua(new t32((byte) 19), new t32((byte) 20));
        nuaVar2.c = 100.0f;
        f2 = nuaVar2;
        nua nuaVar3 = new nua(new t32((byte) 21), new t32((byte) 22));
        nuaVar3.c = 100.0f;
        g2 = nuaVar3;
        nua nuaVar4 = new nua(new t32((byte) 23), new t32((byte) 24));
        nuaVar4.c = 100.0f;
        h2 = nuaVar4;
    }

    public static void D(fya fyaVar, float f) {
        gya gyaVar = fyaVar.m;
        if (gyaVar != null && f == ((float) gyaVar.i)) {
            return;
        }
        fyaVar.d();
        gya gyaVar2 = new gya(f);
        gyaVar2.b(400.0f);
        gyaVar2.a(1.0f);
        gyaVar2.i = f;
        fyaVar.m = gyaVar2;
        fyaVar.h();
    }

    public final void B(float f) {
        D(this.S1, f * 100.0f);
    }

    public final void C(float f) {
        D(this.R1, f * 100.0f);
    }

    public final void E(float f) {
        D(this.T1, f * 100.0f);
        fya fyaVar = this.U1;
        fyaVar.d();
        if (f != 0.0f) {
            gya l = nq1.l(1.0f, 500.0f, 0.75f);
            l.i = 100.0d;
            fyaVar.m = l;
            fyaVar.b = 100.0f;
            fyaVar.c = true;
            fyaVar.a = 4000.0f;
            fyaVar.h();
            return;
        }
        this.Q1 = 1.0f;
    }

    public final void F() {
        if (getMeasuredHeight() != 0 && getMeasuredWidth() != 0 && getLayout() != null) {
            Bitmap bitmap = this.Z1;
            if (bitmap == null || bitmap.getHeight() != getMeasuredHeight() || this.Z1.getWidth() != getMeasuredWidth()) {
                Bitmap bitmap2 = this.Z1;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
                this.Z1 = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                this.a2 = new Canvas(this.Z1);
            }
            this.Z1.eraseColor(0);
            CharSequence transformation = getTransformationMethod().getTransformation(getText(), this);
            StaticLayout staticLayout = new StaticLayout(transformation, getLayout().getPaint(), (int) Math.ceil(getLayout().getPaint().measureText(transformation, 0, transformation.length())), Layout.Alignment.ALIGN_NORMAL, getLineSpacingMultiplier(), getLineSpacingExtra(), getIncludeFontPadding());
            this.a2.save();
            this.a2.translate((getMeasuredWidth() - staticLayout.getWidth()) / 2.0f, (getMeasuredHeight() - staticLayout.getHeight()) / 2.0f);
            staticLayout.draw(this.a2);
            this.a2.restore();
            this.X1 = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.c2 = ofFloat;
            ofFloat.addUpdateListener(new eq1(this, (byte) 15));
            this.c2.setDuration(220L);
            this.c2.start();
        }
    }

    public float getErrorProgress() {
        return this.O1;
    }

    public float getFocusedProgress() {
        return this.N1;
    }

    public float getSuccessProgress() {
        return this.P1;
    }

    public float getSuccessScaleProgress() {
        return this.Q1;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.R1.d();
        this.S1.d();
    }

    @Override
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!isFocused()) {
            m();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zl2 zl2Var;
        ClipDescription primaryClipDescription;
        String str;
        int i;
        if (motionEvent.getAction() == 0) {
            this.d2 = true;
            motionEvent.getX();
            motionEvent.getY();
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (getParent() instanceof zl2) {
                zl2Var = (zl2) getParent();
            } else {
                zl2Var = null;
            }
            if (motionEvent.getAction() == 1 && this.d2) {
                if (isFocused() && zl2Var != null) {
                    ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService(ClipboardManager.class);
                    if (clipboardManager == null || clipboardManager.getPrimaryClipDescription() == null || (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) == null) {
                        return false;
                    }
                    primaryClipDescription.hasMimeType("text/plain");
                    ClipData.Item itemAt = clipboardManager.getPrimaryClip().getItemAt(0);
                    if (itemAt != null && itemAt.getText() != null) {
                        str = itemAt.getText().toString();
                    } else {
                        str = "";
                    }
                    try {
                        i = Integer.parseInt(str);
                    } catch (Exception unused) {
                        i = -1;
                    }
                    if (i > 0) {
                        startActionMode(new mm2(this, (byte) 0));
                    }
                } else {
                    requestFocus();
                }
                setSelection(0);
                if (this.V1) {
                    bm.H3(this);
                }
            }
            this.d2 = false;
        }
        return this.d2;
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        ((ViewGroup) getParent()).invalidate();
        return super.requestFocus(i, rect);
    }

    public void setShowSoftInputOnFocusCompat(boolean z) {
        this.V1 = z;
        setShowSoftInputOnFocus(z);
    }
}
