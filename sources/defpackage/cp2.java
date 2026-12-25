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
public abstract class cp2 extends EditTextBoldCursor {
    public static final n4b h2;
    public static final n4b i2;
    public static final n4b j2;
    public static final n4b k2;
    public float Q1;
    public float R1;
    public float S1;
    public float T1;
    public h8b U1;
    public h8b V1;
    public h8b W1;
    public h8b X1;
    public boolean Y1;
    public float Z1;
    public float a2;
    public boolean b2;
    public Bitmap c2;
    public Canvas d2;
    public ValueAnimator e2;
    public ValueAnimator f2;
    public boolean g2;

    static {
        n4b n4bVar = new n4b(new zz1((byte) 20), new zz1((byte) 21));
        n4bVar.c = 100.0f;
        h2 = n4bVar;
        n4b n4bVar2 = new n4b(new zz1((byte) 22), new zz1((byte) 23));
        n4bVar2.c = 100.0f;
        i2 = n4bVar2;
        n4b n4bVar3 = new n4b(new zz1((byte) 24), new zz1((byte) 25));
        n4bVar3.c = 100.0f;
        j2 = n4bVar3;
        n4b n4bVar4 = new n4b(new zz1((byte) 26), new zz1((byte) 27));
        n4bVar4.c = 100.0f;
        k2 = n4bVar4;
    }

    public static void D(h8b h8bVar, float f) {
        i8b i8bVar = h8bVar.m;
        if (i8bVar != null && f == ((float) i8bVar.i)) {
            return;
        }
        h8bVar.d();
        i8b i8bVar2 = new i8b(f);
        i8bVar2.b(400.0f);
        i8bVar2.a(1.0f);
        i8bVar2.i = f;
        h8bVar.m = i8bVar2;
        h8bVar.h();
    }

    public final void B(float f) {
        D(this.V1, f * 100.0f);
    }

    public final void C(float f) {
        D(this.U1, f * 100.0f);
    }

    public final void E(float f) {
        D(this.W1, f * 100.0f);
        h8b h8bVar = this.X1;
        h8bVar.d();
        if (f != 0.0f) {
            i8b k = bs1.k(1.0f, 500.0f, 0.75f);
            k.i = 100.0d;
            h8bVar.m = k;
            h8bVar.b = 100.0f;
            h8bVar.c = true;
            h8bVar.a = 4000.0f;
            h8bVar.h();
            return;
        }
        this.T1 = 1.0f;
    }

    public final void F() {
        if (getMeasuredHeight() != 0 && getMeasuredWidth() != 0 && getLayout() != null) {
            Bitmap bitmap = this.c2;
            if (bitmap == null || bitmap.getHeight() != getMeasuredHeight() || this.c2.getWidth() != getMeasuredWidth()) {
                Bitmap bitmap2 = this.c2;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
                this.c2 = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                this.d2 = new Canvas(this.c2);
            }
            this.c2.eraseColor(0);
            CharSequence transformation = getTransformationMethod().getTransformation(getText(), this);
            StaticLayout staticLayout = new StaticLayout(transformation, getLayout().getPaint(), (int) Math.ceil(getLayout().getPaint().measureText(transformation, 0, transformation.length())), Layout.Alignment.ALIGN_NORMAL, getLineSpacingMultiplier(), getLineSpacingExtra(), getIncludeFontPadding());
            this.d2.save();
            this.d2.translate((getMeasuredWidth() - staticLayout.getWidth()) / 2.0f, (getMeasuredHeight() - staticLayout.getHeight()) / 2.0f);
            staticLayout.draw(this.d2);
            this.d2.restore();
            this.a2 = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f2 = ofFloat;
            ofFloat.addUpdateListener(new av1(this, (byte) 15));
            this.f2.setDuration(220L);
            this.f2.start();
        }
    }

    public float getErrorProgress() {
        return this.R1;
    }

    public float getFocusedProgress() {
        return this.Q1;
    }

    public float getSuccessProgress() {
        return this.S1;
    }

    public float getSuccessScaleProgress() {
        return this.T1;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U1.d();
        this.V1.d();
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
        po2 po2Var;
        ClipDescription primaryClipDescription;
        String str;
        int i;
        if (motionEvent.getAction() == 0) {
            this.g2 = true;
            motionEvent.getX();
            motionEvent.getY();
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (getParent() instanceof po2) {
                po2Var = (po2) getParent();
            } else {
                po2Var = null;
            }
            if (motionEvent.getAction() == 1 && this.g2) {
                if (isFocused() && po2Var != null) {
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
                        startActionMode(new bp2(this, (byte) 0));
                    }
                } else {
                    requestFocus();
                }
                setSelection(0);
                if (this.Y1) {
                    cn.I3(this);
                }
            }
            this.g2 = false;
        }
        return this.g2;
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        ((ViewGroup) getParent()).invalidate();
        return super.requestFocus(i, rect);
    }

    public void setShowSoftInputOnFocusCompat(boolean z) {
        this.Y1 = z;
        setShowSoftInputOnFocus(z);
    }
}
