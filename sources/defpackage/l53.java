package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class l53 extends FrameLayout {
    public boolean E;
    public final dhb a;
    public final um b;
    public final um c;
    public final k53 d;
    public final FrameLayout e;
    public final i53 f;
    public final t53 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final u53 x;
    public wdb y;

    public l53(Context context, dhb dhbVar) {
        super(context);
        this.r = 0.0f;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new Object();
        this.a = dhbVar;
        k53 k53Var = new k53(this, context);
        this.d = k53Var;
        k63 k63Var = k63.h;
        this.b = new um(k53Var, 0L, 320L, k63Var);
        this.c = new um(this, 0L, 360L, k63Var);
        i53 i53Var = new i53(this, context, (byte) 0);
        this.f = i53Var;
        i53Var.setListener(new vu2(this));
        addView(i53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, sye.e(-1, -1, 119));
        t53 t53Var = new t53(context);
        this.h = t53Var;
        t53Var.setListener(new j53(this, (byte) 0));
        frameLayout.addView(t53Var, sye.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, sye.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        zt2.s(textView, 1, 14.0f);
        textView.setBackground(wtb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(qf6.M0(2131752562, null));
        textView.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        frameLayout2.addView(textView, sye.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final l53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l53 l53Var = this.b;
                switch (b) {
                    case 0:
                        ((zgb) l53Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        l53Var.f.l(true);
                        t53 t53Var2 = l53Var.h;
                        t53Var2.setRotated(false);
                        t53Var2.setMirrored(false);
                        t53Var2.b(0.0f);
                        l53Var.d.invalidate();
                        return;
                    default:
                        wdb wdbVar = l53Var.y;
                        if (wdbVar != null) {
                            wdbVar.m0 = new es6();
                            l53Var.f.a(l53Var.y.m0);
                            wdb wdbVar2 = l53Var.y;
                            wdbVar2.m0.z = wdbVar2.Q;
                        }
                        ((zgb) l53Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        textView2.setBackground(wtb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(qf6.M0(2131751653, null));
        textView2.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        frameLayout2.addView(textView2, sye.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final l53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l53 l53Var = this.b;
                switch (b) {
                    case 0:
                        ((zgb) l53Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        l53Var.f.l(true);
                        t53 t53Var2 = l53Var.h;
                        t53Var2.setRotated(false);
                        t53Var2.setMirrored(false);
                        t53Var2.b(0.0f);
                        l53Var.d.invalidate();
                        return;
                    default:
                        wdb wdbVar = l53Var.y;
                        if (wdbVar != null) {
                            wdbVar.m0 = new es6();
                            l53Var.f.a(l53Var.y.m0);
                            wdb wdbVar2 = l53Var.y;
                            wdbVar2.m0.z = wdbVar2.Q;
                        }
                        ((zgb) l53Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(pl.o());
        textView3.setBackground(wtb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(qf6.M0(2131744326, null));
        textView3.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        frameLayout2.addView(textView3, sye.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final l53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l53 l53Var = this.b;
                switch (b) {
                    case 0:
                        ((zgb) l53Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        l53Var.f.l(true);
                        t53 t53Var2 = l53Var.h;
                        t53Var2.setRotated(false);
                        t53Var2.setMirrored(false);
                        t53Var2.b(0.0f);
                        l53Var.d.invalidate();
                        return;
                    default:
                        wdb wdbVar = l53Var.y;
                        if (wdbVar != null) {
                            wdbVar.m0 = new es6();
                            l53Var.f.a(l53Var.y.m0);
                            wdb wdbVar2 = l53Var.y;
                            wdbVar2.m0.z = wdbVar2.Q;
                        }
                        ((zgb) l53Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
    }

    public int getCurrentHeight() {
        wdb wdbVar = this.y;
        if (wdbVar == null) {
            return 1;
        }
        int i = wdbVar.Q;
        dhb dhbVar = this.a;
        if (i != 90 && i != 270) {
            return dhbVar.getContentHeight();
        }
        return dhbVar.getContentWidth();
    }

    public int getCurrentWidth() {
        wdb wdbVar = this.y;
        if (wdbVar == null) {
            return 1;
        }
        int i = wdbVar.Q;
        dhb dhbVar = this.a;
        if (i != 90 && i != 270) {
            return dhbVar.getContentWidth();
        }
        return dhbVar.getContentHeight();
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
        this.f.setBottomPadding(pl.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        k53 k53Var = this.d;
        k53Var.setAlpha(f);
        k53Var.invalidate();
        i53 i53Var = this.f;
        CropAreaView cropAreaView = i53Var.a;
        CropAreaView cropAreaView2 = i53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(wdb wdbVar) {
        u53 u53Var;
        boolean z;
        if (wdbVar == null) {
            return;
        }
        this.y = wdbVar;
        this.E = false;
        i53 i53Var = this.f;
        i53Var.K = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        dhb dhbVar = this.a;
        dhbVar.getLocationOnScreen(iArr);
        es6 es6Var = wdbVar.m0;
        if (es6Var == null) {
            es6Var = null;
        }
        i53Var.p(wdbVar.Q, this.x, es6Var);
        float rotation = i53Var.getRotation();
        t53 t53Var = this.h;
        t53Var.setRotation(rotation);
        um umVar = this.b;
        if (es6Var != null) {
            t53Var.b(es6Var.d);
            if (es6Var.k != 0) {
                z = true;
            } else {
                z = false;
            }
            t53Var.setRotated(z);
            t53Var.setMirrored(es6Var.l);
            umVar.f(es6Var.l, false);
        } else {
            t53Var.b(0.0f);
            t53Var.setRotated(false);
            t53Var.setMirrored(false);
            umVar.getClass();
            umVar.e(false, 0.0f);
        }
        i53Var.r(false);
        this.c.e(true, u53Var.i);
        k53 k53Var = this.d;
        k53Var.setVisibility(0);
        k53Var.invalidate();
        dhbVar.setCropEditorDrawing(this);
    }
}
