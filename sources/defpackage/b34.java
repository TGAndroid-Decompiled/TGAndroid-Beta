package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class b34 extends View {
    public kr2 a;
    public boolean b;
    public final int c;
    public pn d;
    public final c34 e;
    public ImageReceiver f;
    public long h;
    public ImageReceiver n;
    public final p71 r;
    public boolean s;

    public b34(Context context, c34 c34Var) {
        super(context);
        this.c = mfe.w0;
        this.r = new p71(this);
        setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
        this.e = c34Var;
    }

    public final void a(TLRPC.Document document, boolean z) {
        long j;
        int i;
        long j2 = this.h;
        if (document == null) {
            j = 0;
        } else {
            j = document.id;
        }
        if (j2 != j) {
            pn pnVar = this.d;
            if (pnVar != null) {
                pnVar.o(this);
            }
            if (document != null) {
                int i2 = 1;
                this.b = true;
                this.h = document.id;
                int i3 = y34.B1;
                if (!z) {
                    i2 = 16388;
                }
                if (il6.e(i2)) {
                    i = 3;
                } else {
                    i = 13;
                }
                pn l = pn.l(this.c, i, document);
                this.d = l;
                if (this.s) {
                    l.b(this);
                    return;
                }
                return;
            }
            this.b = false;
            this.h = 0L;
            this.d = null;
        }
    }

    public float getScale() {
        return this.r.a(0.15f);
    }

    @Override
    public final void invalidate() {
        this.e.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.s = true;
        pn pnVar = this.d;
        if (pnVar != null) {
            pnVar.b(this);
        }
        ImageReceiver imageReceiver = this.f;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s = false;
        pn pnVar = this.d;
        if (pnVar != null) {
            pnVar.o(this);
        }
        ImageReceiver imageReceiver = this.f;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver = this.f;
        if (imageReceiver != null) {
            imageReceiver.h0(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.f.g(canvas);
            return;
        }
        pn pnVar = this.d;
        if (pnVar != null) {
            pnVar.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.d.draw(canvas);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    public void setDrawable(Drawable drawable) {
        pn pnVar = this.d;
        if (pnVar != null) {
            pnVar.o(this);
        }
        this.d = null;
        this.h = 0L;
        this.b = false;
        if (this.f == null) {
            ImageReceiver imageReceiver = new ImageReceiver(null);
            this.f = imageReceiver;
            imageReceiver.l0(7);
            ImageReceiver imageReceiver2 = this.f;
            imageReceiver2.V0 = true;
            if (this.s) {
                imageReceiver2.H();
            }
        }
        this.f.f0(drawable);
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.r.c(z);
    }

    public void setSticker(TLRPC.Document document) {
        View view;
        String str;
        this.b = false;
        if (document != null) {
            long j = this.h;
            long j2 = document.id;
            if (j != j2) {
                this.h = j2;
                if (this.f == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    this.f = imageReceiver;
                    imageReceiver.l0(7);
                    ImageReceiver imageReceiver2 = this.f;
                    imageReceiver2.V0 = true;
                    if (this.s) {
                        imageReceiver2.H();
                    }
                }
                ImageReceiver imageReceiver3 = this.f;
                if (!this.b) {
                    view = this;
                } else {
                    view = this.e;
                }
                imageReceiver3.o0(view);
                TLRPC.PhotoSize y = hk4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    str = "80_80_g";
                } else {
                    str = "80_80";
                }
                if (!il6.e(1)) {
                    str = str.concat("_firstframe");
                }
                this.f.Y(oz5.b(document), str, oz5.c(y, document), "80_80", null, 0L, null, document, 0);
                return;
            }
            return;
        }
        ImageReceiver imageReceiver4 = this.f;
        if (imageReceiver4 != null) {
            this.h = 0L;
            imageReceiver4.f();
        }
    }
}
