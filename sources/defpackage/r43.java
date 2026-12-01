package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class r43 extends FrameLayout {
    public boolean E;
    public final jgb a;
    public final lm b;
    public final lm c;
    public final q43 d;
    public final FrameLayout e;
    public final o43 f;
    public final z43 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final a53 x;
    public cdb y;

    public r43(Context context, jgb jgbVar) {
        super(context);
        this.r = 0.0f;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new Object();
        this.a = jgbVar;
        q43 q43Var = new q43(this, context);
        this.d = q43Var;
        q53 q53Var = q53.h;
        this.b = new lm(q43Var, 0L, 320L, q53Var);
        this.c = new lm(this, 0L, 360L, q53Var);
        o43 o43Var = new o43(this, context, (byte) 0);
        this.f = o43Var;
        o43Var.setListener(new m25(this));
        addView(o43Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, uxe.e(-1, -1, 119));
        z43 z43Var = new z43(context);
        this.h = z43Var;
        z43Var.setListener(new p43(this, (byte) 0));
        frameLayout.addView(z43Var, uxe.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, uxe.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        et2.s(textView, 1, 14.0f);
        textView.setBackground(ctb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(ve6.M0(2131752562, null));
        textView.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView, uxe.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final r43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r43 r43Var = this.b;
                switch (b) {
                    case 0:
                        ((fgb) r43Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        r43Var.f.l(true);
                        z43 z43Var2 = r43Var.h;
                        z43Var2.setRotated(false);
                        z43Var2.setMirrored(false);
                        z43Var2.b(0.0f);
                        r43Var.d.invalidate();
                        return;
                    default:
                        cdb cdbVar = r43Var.y;
                        if (cdbVar != null) {
                            cdbVar.m0 = new kr6();
                            r43Var.f.a(r43Var.y.m0);
                            cdb cdbVar2 = r43Var.y;
                            cdbVar2.m0.z = cdbVar2.Q;
                        }
                        ((fgb) r43Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setBackground(ctb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(ve6.M0(2131751653, null));
        textView2.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView2, uxe.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final r43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r43 r43Var = this.b;
                switch (b) {
                    case 0:
                        ((fgb) r43Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        r43Var.f.l(true);
                        z43 z43Var2 = r43Var.h;
                        z43Var2.setRotated(false);
                        z43Var2.setMirrored(false);
                        z43Var2.b(0.0f);
                        r43Var.d.invalidate();
                        return;
                    default:
                        cdb cdbVar = r43Var.y;
                        if (cdbVar != null) {
                            cdbVar.m0 = new kr6();
                            r43Var.f.a(r43Var.y.m0);
                            cdb cdbVar2 = r43Var.y;
                            cdbVar2.m0.z = cdbVar2.Q;
                        }
                        ((fgb) r43Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(gl.o());
        textView3.setBackground(ctb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(ve6.M0(2131744334, null));
        textView3.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView3, uxe.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final r43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                r43 r43Var = this.b;
                switch (b) {
                    case 0:
                        ((fgb) r43Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        r43Var.f.l(true);
                        z43 z43Var2 = r43Var.h;
                        z43Var2.setRotated(false);
                        z43Var2.setMirrored(false);
                        z43Var2.b(0.0f);
                        r43Var.d.invalidate();
                        return;
                    default:
                        cdb cdbVar = r43Var.y;
                        if (cdbVar != null) {
                            cdbVar.m0 = new kr6();
                            r43Var.f.a(r43Var.y.m0);
                            cdb cdbVar2 = r43Var.y;
                            cdbVar2.m0.z = cdbVar2.Q;
                        }
                        ((fgb) r43Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
    }

    public int getCurrentHeight() {
        cdb cdbVar = this.y;
        if (cdbVar == null) {
            return 1;
        }
        int i = cdbVar.Q;
        jgb jgbVar = this.a;
        if (i != 90 && i != 270) {
            return jgbVar.getContentHeight();
        }
        return jgbVar.getContentWidth();
    }

    public int getCurrentWidth() {
        cdb cdbVar = this.y;
        if (cdbVar == null) {
            return 1;
        }
        int i = cdbVar.Q;
        jgb jgbVar = this.a;
        if (i != 90 && i != 270) {
            return jgbVar.getContentWidth();
        }
        return jgbVar.getContentHeight();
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
        this.f.setBottomPadding(gl.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        q43 q43Var = this.d;
        q43Var.setAlpha(f);
        q43Var.invalidate();
        o43 o43Var = this.f;
        CropAreaView cropAreaView = o43Var.a;
        CropAreaView cropAreaView2 = o43Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(cdb cdbVar) {
        a53 a53Var;
        boolean z;
        if (cdbVar == null) {
            return;
        }
        this.y = cdbVar;
        this.E = false;
        o43 o43Var = this.f;
        o43Var.K = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        jgb jgbVar = this.a;
        jgbVar.getLocationOnScreen(iArr);
        kr6 kr6Var = cdbVar.m0;
        if (kr6Var == null) {
            kr6Var = null;
        }
        o43Var.p(cdbVar.Q, this.x, kr6Var);
        float rotation = o43Var.getRotation();
        z43 z43Var = this.h;
        z43Var.setRotation(rotation);
        lm lmVar = this.b;
        if (kr6Var != null) {
            z43Var.b(kr6Var.d);
            if (kr6Var.k != 0) {
                z = true;
            } else {
                z = false;
            }
            z43Var.setRotated(z);
            z43Var.setMirrored(kr6Var.l);
            lmVar.f(kr6Var.l, false);
        } else {
            z43Var.b(0.0f);
            z43Var.setRotated(false);
            z43Var.setMirrored(false);
            lmVar.getClass();
            lmVar.e(false, 0.0f);
        }
        o43Var.r(false);
        this.c.e(true, a53Var.i);
        q43 q43Var = this.d;
        q43Var.setVisibility(0);
        q43Var.invalidate();
        jgbVar.setCropEditorDrawing(this);
    }
}
