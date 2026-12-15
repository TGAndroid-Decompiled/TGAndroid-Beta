package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class g63 extends FrameLayout {
    public boolean E;
    public final clb a;
    public final gn b;
    public final gn c;
    public final f63 d;
    public final FrameLayout e;
    public final d63 f;
    public final o63 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final p63 x;
    public whb y;

    public g63(Context context, clb clbVar) {
        super(context);
        this.r = 0.0f;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new Object();
        this.a = clbVar;
        f63 f63Var = new f63(this, context);
        this.d = f63Var;
        f73 f73Var = f73.h;
        this.b = new gn(f63Var, 0L, 320L, f73Var);
        this.c = new gn(this, 0L, 360L, f73Var);
        d63 d63Var = new d63(this, context, (byte) 0);
        this.f = d63Var;
        d63Var.setListener(new ui9(this));
        addView(d63Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, x2f.e(-1, -1, 119));
        o63 o63Var = new o63(context);
        this.h = o63Var;
        o63Var.setListener(new e63(this, (byte) 0));
        frameLayout.addView(o63Var, x2f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, x2f.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        zu2.r(textView, 1, 14.0f);
        textView.setBackground(vxb.c0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(fi6.M0(2131752564, null));
        textView.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView, x2f.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final g63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g63 g63Var = this.b;
                switch (b) {
                    case 0:
                        ((ykb) g63Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        g63Var.f.l(true);
                        o63 o63Var2 = g63Var.h;
                        o63Var2.setRotated(false);
                        o63Var2.setMirrored(false);
                        o63Var2.b(0.0f);
                        g63Var.d.invalidate();
                        return;
                    default:
                        whb whbVar = g63Var.y;
                        if (whbVar != null) {
                            whbVar.m0 = new iu6();
                            g63Var.f.a(g63Var.y.m0);
                            whb whbVar2 = g63Var.y;
                            whbVar2.m0.z = whbVar2.Q;
                        }
                        ((ykb) g63Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setBackground(vxb.c0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(fi6.M0(2131751655, null));
        textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView2, x2f.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final g63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g63 g63Var = this.b;
                switch (b) {
                    case 0:
                        ((ykb) g63Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        g63Var.f.l(true);
                        o63 o63Var2 = g63Var.h;
                        o63Var2.setRotated(false);
                        o63Var2.setMirrored(false);
                        o63Var2.b(0.0f);
                        g63Var.d.invalidate();
                        return;
                    default:
                        whb whbVar = g63Var.y;
                        if (whbVar != null) {
                            whbVar.m0 = new iu6();
                            g63Var.f.a(g63Var.y.m0);
                            whb whbVar2 = g63Var.y;
                            whbVar2.m0.z = whbVar2.Q;
                        }
                        ((ykb) g63Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.o());
        textView3.setBackground(vxb.c0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(fi6.M0(2131744245, null));
        textView3.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView3, x2f.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final g63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g63 g63Var = this.b;
                switch (b) {
                    case 0:
                        ((ykb) g63Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        g63Var.f.l(true);
                        o63 o63Var2 = g63Var.h;
                        o63Var2.setRotated(false);
                        o63Var2.setMirrored(false);
                        o63Var2.b(0.0f);
                        g63Var.d.invalidate();
                        return;
                    default:
                        whb whbVar = g63Var.y;
                        if (whbVar != null) {
                            whbVar.m0 = new iu6();
                            g63Var.f.a(g63Var.y.m0);
                            whb whbVar2 = g63Var.y;
                            whbVar2.m0.z = whbVar2.Q;
                        }
                        ((ykb) g63Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
    }

    public int getCurrentHeight() {
        whb whbVar = this.y;
        if (whbVar == null) {
            return 1;
        }
        int i = whbVar.Q;
        clb clbVar = this.a;
        if (i != 90 && i != 270) {
            return clbVar.getContentHeight();
        }
        return clbVar.getContentWidth();
    }

    public int getCurrentWidth() {
        whb whbVar = this.y;
        if (whbVar == null) {
            return 1;
        }
        int i = whbVar.Q;
        clb clbVar = this.a;
        if (i != 90 && i != 270) {
            return clbVar.getContentWidth();
        }
        return clbVar.getContentHeight();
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
        this.f.setBottomPadding(bm.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        f63 f63Var = this.d;
        f63Var.setAlpha(f);
        f63Var.invalidate();
        d63 d63Var = this.f;
        CropAreaView cropAreaView = d63Var.a;
        CropAreaView cropAreaView2 = d63Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(whb whbVar) {
        p63 p63Var;
        boolean z;
        if (whbVar == null) {
            return;
        }
        this.y = whbVar;
        this.E = false;
        d63 d63Var = this.f;
        d63Var.K = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        clb clbVar = this.a;
        clbVar.getLocationOnScreen(iArr);
        iu6 iu6Var = whbVar.m0;
        if (iu6Var == null) {
            iu6Var = null;
        }
        d63Var.p(whbVar.Q, this.x, iu6Var);
        float rotation = d63Var.getRotation();
        o63 o63Var = this.h;
        o63Var.setRotation(rotation);
        gn gnVar = this.b;
        if (iu6Var != null) {
            o63Var.b(iu6Var.d);
            if (iu6Var.k != 0) {
                z = true;
            } else {
                z = false;
            }
            o63Var.setRotated(z);
            o63Var.setMirrored(iu6Var.l);
            gnVar.f(iu6Var.l, false);
        } else {
            o63Var.b(0.0f);
            o63Var.setRotated(false);
            o63Var.setMirrored(false);
            gnVar.getClass();
            gnVar.e(false, 0.0f);
        }
        d63Var.r(false);
        this.c.e(true, p63Var.i);
        f63 f63Var = this.d;
        f63Var.setVisibility(0);
        f63Var.invalidate();
        clbVar.setCropEditorDrawing(this);
    }
}
