package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class k53 extends FrameLayout {
    public boolean E;
    public final chb a;
    public final tm b;
    public final tm c;
    public final j53 d;
    public final FrameLayout e;
    public final h53 f;
    public final s53 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final t53 x;
    public vdb y;

    public k53(Context context, chb chbVar) {
        super(context);
        this.r = 0.0f;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new Object();
        this.a = chbVar;
        j53 j53Var = new j53(this, context);
        this.d = j53Var;
        j63 j63Var = j63.h;
        this.b = new tm(j53Var, 0L, 320L, j63Var);
        this.c = new tm(this, 0L, 360L, j63Var);
        h53 h53Var = new h53(this, context, (byte) 0);
        this.f = h53Var;
        h53Var.setListener(new uu2(this));
        addView(h53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, sye.e(-1, -1, 119));
        s53 s53Var = new s53(context);
        this.h = s53Var;
        s53Var.setListener(new i53(this, (byte) 0));
        frameLayout.addView(s53Var, sye.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, sye.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        wt2.t(textView, 1, 14.0f);
        textView.setBackground(wtb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(of6.M0(2131752562, null));
        textView.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        frameLayout2.addView(textView, sye.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final k53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                k53 k53Var = this.b;
                switch (b) {
                    case 0:
                        ((ygb) k53Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        k53Var.f.l(true);
                        s53 s53Var2 = k53Var.h;
                        s53Var2.setRotated(false);
                        s53Var2.setMirrored(false);
                        s53Var2.b(0.0f);
                        k53Var.d.invalidate();
                        return;
                    default:
                        vdb vdbVar = k53Var.y;
                        if (vdbVar != null) {
                            vdbVar.m0 = new cs6();
                            k53Var.f.a(k53Var.y.m0);
                            vdb vdbVar2 = k53Var.y;
                            vdbVar2.m0.z = vdbVar2.Q;
                        }
                        ((ygb) k53Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        textView2.setBackground(wtb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(of6.M0(2131751653, null));
        textView2.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        frameLayout2.addView(textView2, sye.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final k53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                k53 k53Var = this.b;
                switch (b) {
                    case 0:
                        ((ygb) k53Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        k53Var.f.l(true);
                        s53 s53Var2 = k53Var.h;
                        s53Var2.setRotated(false);
                        s53Var2.setMirrored(false);
                        s53Var2.b(0.0f);
                        k53Var.d.invalidate();
                        return;
                    default:
                        vdb vdbVar = k53Var.y;
                        if (vdbVar != null) {
                            vdbVar.m0 = new cs6();
                            k53Var.f.a(k53Var.y.m0);
                            vdb vdbVar2 = k53Var.y;
                            vdbVar2.m0.z = vdbVar2.Q;
                        }
                        ((ygb) k53Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(ol.o());
        textView3.setBackground(wtb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(of6.M0(2131744328, null));
        textView3.setPadding(ol.M(12.0f), 0, ol.M(12.0f), 0);
        frameLayout2.addView(textView3, sye.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final k53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                k53 k53Var = this.b;
                switch (b) {
                    case 0:
                        ((ygb) k53Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        k53Var.f.l(true);
                        s53 s53Var2 = k53Var.h;
                        s53Var2.setRotated(false);
                        s53Var2.setMirrored(false);
                        s53Var2.b(0.0f);
                        k53Var.d.invalidate();
                        return;
                    default:
                        vdb vdbVar = k53Var.y;
                        if (vdbVar != null) {
                            vdbVar.m0 = new cs6();
                            k53Var.f.a(k53Var.y.m0);
                            vdb vdbVar2 = k53Var.y;
                            vdbVar2.m0.z = vdbVar2.Q;
                        }
                        ((ygb) k53Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
    }

    public int getCurrentHeight() {
        vdb vdbVar = this.y;
        if (vdbVar == null) {
            return 1;
        }
        int i = vdbVar.Q;
        chb chbVar = this.a;
        if (i != 90 && i != 270) {
            return chbVar.getContentHeight();
        }
        return chbVar.getContentWidth();
    }

    public int getCurrentWidth() {
        vdb vdbVar = this.y;
        if (vdbVar == null) {
            return 1;
        }
        int i = vdbVar.Q;
        chb chbVar = this.a;
        if (i != 90 && i != 270) {
            return chbVar.getContentWidth();
        }
        return chbVar.getContentHeight();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public float getAppearProgress() {
        return this.r;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f.setBottomPadding(ol.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        j53 j53Var = this.d;
        j53Var.setAlpha(f);
        j53Var.invalidate();
        h53 h53Var = this.f;
        CropAreaView cropAreaView = h53Var.a;
        CropAreaView cropAreaView2 = h53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(vdb vdbVar) {
        t53 t53Var;
        boolean z;
        if (vdbVar == null) {
            return;
        }
        this.y = vdbVar;
        this.E = false;
        h53 h53Var = this.f;
        h53Var.K = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        chb chbVar = this.a;
        chbVar.getLocationOnScreen(iArr);
        cs6 cs6Var = vdbVar.m0;
        if (cs6Var == null) {
            cs6Var = null;
        }
        h53Var.p(vdbVar.Q, this.x, cs6Var);
        float rotation = h53Var.getRotation();
        s53 s53Var = this.h;
        s53Var.setRotation(rotation);
        tm tmVar = this.b;
        if (cs6Var != null) {
            s53Var.b(cs6Var.d);
            if (cs6Var.k != 0) {
                z = true;
            } else {
                z = false;
            }
            s53Var.setRotated(z);
            s53Var.setMirrored(cs6Var.l);
            tmVar.f(cs6Var.l, false);
        } else {
            s53Var.b(0.0f);
            s53Var.setRotated(false);
            s53Var.setMirrored(false);
            tmVar.getClass();
            tmVar.e(false, 0.0f);
        }
        h53Var.r(false);
        this.c.e(true, t53Var.i);
        j53 j53Var = this.d;
        j53Var.setVisibility(0);
        j53Var.invalidate();
        chbVar.setCropEditorDrawing(this);
    }
}
