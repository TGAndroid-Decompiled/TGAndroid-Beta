package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class u53 extends FrameLayout {
    public boolean E;
    public final vjb a;
    public final gn b;
    public final gn c;
    public final t53 d;
    public final FrameLayout e;
    public final r53 f;
    public final c63 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final d63 x;
    public pgb y;

    public u53(Context context, vjb vjbVar) {
        super(context);
        this.r = 0.0f;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new Object();
        this.a = vjbVar;
        t53 t53Var = new t53(this, context);
        this.d = t53Var;
        t63 t63Var = t63.h;
        this.b = new gn(t53Var, 0L, 320L, t63Var);
        this.c = new gn(this, 0L, 360L, t63Var);
        r53 r53Var = new r53(this, context, (byte) 0);
        this.f = r53Var;
        r53Var.setListener(new xu9(this, (byte) 19));
        addView(r53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, k1f.e(-1, -1, 119));
        c63 c63Var = new c63(context);
        this.h = c63Var;
        c63Var.setListener(new s53(this, (byte) 0));
        frameLayout.addView(c63Var, k1f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, k1f.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        lu2.s(textView, 1, 14.0f);
        textView.setBackground(nwb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(kh6.M0(2131752563, null));
        textView.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView, k1f.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final u53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u53 u53Var = this.b;
                switch (b) {
                    case 0:
                        ((rjb) u53Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        u53Var.f.l(true);
                        c63 c63Var2 = u53Var.h;
                        c63Var2.setRotated(false);
                        c63Var2.setMirrored(false);
                        c63Var2.b(0.0f);
                        u53Var.d.invalidate();
                        return;
                    default:
                        pgb pgbVar = u53Var.y;
                        if (pgbVar != null) {
                            pgbVar.m0 = new zt6();
                            u53Var.f.a(u53Var.y.m0);
                            pgb pgbVar2 = u53Var.y;
                            pgbVar2.m0.z = pgbVar2.Q;
                        }
                        ((rjb) u53Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setBackground(nwb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(kh6.M0(2131751654, null));
        textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView2, k1f.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final u53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u53 u53Var = this.b;
                switch (b) {
                    case 0:
                        ((rjb) u53Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        u53Var.f.l(true);
                        c63 c63Var2 = u53Var.h;
                        c63Var2.setRotated(false);
                        c63Var2.setMirrored(false);
                        c63Var2.b(0.0f);
                        u53Var.d.invalidate();
                        return;
                    default:
                        pgb pgbVar = u53Var.y;
                        if (pgbVar != null) {
                            pgbVar.m0 = new zt6();
                            u53Var.f.a(u53Var.y.m0);
                            pgb pgbVar2 = u53Var.y;
                            pgbVar2.m0.z = pgbVar2.Q;
                        }
                        ((rjb) u53Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.o());
        textView3.setBackground(nwb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(kh6.M0(2131744275, null));
        textView3.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView3, k1f.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final u53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u53 u53Var = this.b;
                switch (b) {
                    case 0:
                        ((rjb) u53Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        u53Var.f.l(true);
                        c63 c63Var2 = u53Var.h;
                        c63Var2.setRotated(false);
                        c63Var2.setMirrored(false);
                        c63Var2.b(0.0f);
                        u53Var.d.invalidate();
                        return;
                    default:
                        pgb pgbVar = u53Var.y;
                        if (pgbVar != null) {
                            pgbVar.m0 = new zt6();
                            u53Var.f.a(u53Var.y.m0);
                            pgb pgbVar2 = u53Var.y;
                            pgbVar2.m0.z = pgbVar2.Q;
                        }
                        ((rjb) u53Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
    }

    public int getCurrentHeight() {
        pgb pgbVar = this.y;
        if (pgbVar == null) {
            return 1;
        }
        int i = pgbVar.Q;
        vjb vjbVar = this.a;
        if (i != 90 && i != 270) {
            return vjbVar.getContentHeight();
        }
        return vjbVar.getContentWidth();
    }

    public int getCurrentWidth() {
        pgb pgbVar = this.y;
        if (pgbVar == null) {
            return 1;
        }
        int i = pgbVar.Q;
        vjb vjbVar = this.a;
        if (i != 90 && i != 270) {
            return vjbVar.getContentWidth();
        }
        return vjbVar.getContentHeight();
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
        t53 t53Var = this.d;
        t53Var.setAlpha(f);
        t53Var.invalidate();
        r53 r53Var = this.f;
        CropAreaView cropAreaView = r53Var.a;
        CropAreaView cropAreaView2 = r53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(pgb pgbVar) {
        d63 d63Var;
        boolean z;
        if (pgbVar == null) {
            return;
        }
        this.y = pgbVar;
        this.E = false;
        r53 r53Var = this.f;
        r53Var.K = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        vjb vjbVar = this.a;
        vjbVar.getLocationOnScreen(iArr);
        zt6 zt6Var = pgbVar.m0;
        if (zt6Var == null) {
            zt6Var = null;
        }
        r53Var.p(pgbVar.Q, this.x, zt6Var);
        float rotation = r53Var.getRotation();
        c63 c63Var = this.h;
        c63Var.setRotation(rotation);
        gn gnVar = this.b;
        if (zt6Var != null) {
            c63Var.b(zt6Var.d);
            if (zt6Var.k != 0) {
                z = true;
            } else {
                z = false;
            }
            c63Var.setRotated(z);
            c63Var.setMirrored(zt6Var.l);
            gnVar.f(zt6Var.l, false);
        } else {
            c63Var.b(0.0f);
            c63Var.setRotated(false);
            c63Var.setMirrored(false);
            gnVar.getClass();
            gnVar.e(false, 0.0f);
        }
        r53Var.r(false);
        this.c.e(true, d63Var.i);
        t53 t53Var = this.d;
        t53Var.setVisibility(0);
        t53Var.invalidate();
        vjbVar.setCropEditorDrawing(this);
    }
}
