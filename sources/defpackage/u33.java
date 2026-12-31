package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class u33 extends FrameLayout {
    public boolean H;
    public final deb a;
    public final un b;
    public final un c;
    public final t33 d;
    public final FrameLayout e;
    public final r33 f;
    public final c43 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final d43 x;
    public bbb y;

    public u33(Context context, deb debVar) {
        super(context);
        this.r = 0.0f;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new Object();
        this.a = debVar;
        t33 t33Var = new t33(this, context);
        this.d = t33Var;
        t43 t43Var = t43.h;
        this.b = new un(t33Var, 0L, 320L, t43Var);
        this.c = new un(this, 0L, 360L, t43Var);
        r33 r33Var = new r33(this, context, (byte) 0);
        this.f = r33Var;
        r33Var.setListener(new tm6(this, (byte) 23));
        addView(r33Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, g2i.e(-1, -1, 119));
        c43 c43Var = new c43(context);
        this.h = c43Var;
        c43Var.setListener(new s33(this, (byte) 0));
        frameLayout.addView(c43Var, g2i.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, g2i.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        os2.t(textView, 1, 14.0f);
        textView.setBackground(ave.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(rf6.M0(2131752532, null));
        textView.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        frameLayout2.addView(textView, g2i.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final u33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u33 u33Var = this.b;
                switch (b) {
                    case 0:
                        ((zdb) u33Var).I.l0(-1, false, true);
                        return;
                    case 1:
                        u33Var.f.l(true);
                        c43 c43Var2 = u33Var.h;
                        c43Var2.setRotated(false);
                        c43Var2.setMirrored(false);
                        c43Var2.b(0.0f);
                        u33Var.d.invalidate();
                        return;
                    default:
                        bbb bbbVar = u33Var.y;
                        if (bbbVar != null) {
                            bbbVar.m0 = new wr6();
                            u33Var.f.a(u33Var.y.m0);
                            bbb bbbVar2 = u33Var.y;
                            bbbVar2.m0.z = bbbVar2.Q;
                        }
                        ((zdb) u33Var).I.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pm.o());
        textView2.setBackground(ave.d0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(rf6.M0(2131751619, null));
        textView2.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        frameLayout2.addView(textView2, g2i.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final u33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u33 u33Var = this.b;
                switch (b) {
                    case 0:
                        ((zdb) u33Var).I.l0(-1, false, true);
                        return;
                    case 1:
                        u33Var.f.l(true);
                        c43 c43Var2 = u33Var.h;
                        c43Var2.setRotated(false);
                        c43Var2.setMirrored(false);
                        c43Var2.b(0.0f);
                        u33Var.d.invalidate();
                        return;
                    default:
                        bbb bbbVar = u33Var.y;
                        if (bbbVar != null) {
                            bbbVar.m0 = new wr6();
                            u33Var.f.a(u33Var.y.m0);
                            bbb bbbVar2 = u33Var.y;
                            bbbVar2.m0.z = bbbVar2.Q;
                        }
                        ((zdb) u33Var).I.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(pm.o());
        textView3.setBackground(ave.d0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(rf6.M0(2131744102, null));
        textView3.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        frameLayout2.addView(textView3, g2i.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final u33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u33 u33Var = this.b;
                switch (b) {
                    case 0:
                        ((zdb) u33Var).I.l0(-1, false, true);
                        return;
                    case 1:
                        u33Var.f.l(true);
                        c43 c43Var2 = u33Var.h;
                        c43Var2.setRotated(false);
                        c43Var2.setMirrored(false);
                        c43Var2.b(0.0f);
                        u33Var.d.invalidate();
                        return;
                    default:
                        bbb bbbVar = u33Var.y;
                        if (bbbVar != null) {
                            bbbVar.m0 = new wr6();
                            u33Var.f.a(u33Var.y.m0);
                            bbb bbbVar2 = u33Var.y;
                            bbbVar2.m0.z = bbbVar2.Q;
                        }
                        ((zdb) u33Var).I.l0(-1, false, true);
                        return;
                }
            }
        });
    }

    public int getCurrentHeight() {
        bbb bbbVar = this.y;
        if (bbbVar == null) {
            return 1;
        }
        int i = bbbVar.Q;
        deb debVar = this.a;
        if (i != 90 && i != 270) {
            return debVar.getContentHeight();
        }
        return debVar.getContentWidth();
    }

    public int getCurrentWidth() {
        bbb bbbVar = this.y;
        if (bbbVar == null) {
            return 1;
        }
        int i = bbbVar.Q;
        deb debVar = this.a;
        if (i != 90 && i != 270) {
            return debVar.getContentWidth();
        }
        return debVar.getContentHeight();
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
        this.f.setBottomPadding(pm.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        t33 t33Var = this.d;
        t33Var.setAlpha(f);
        t33Var.invalidate();
        r33 r33Var = this.f;
        CropAreaView cropAreaView = r33Var.a;
        CropAreaView cropAreaView2 = r33Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(bbb bbbVar) {
        d43 d43Var;
        boolean z;
        if (bbbVar == null) {
            return;
        }
        this.y = bbbVar;
        this.H = false;
        r33 r33Var = this.f;
        r33Var.N = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        deb debVar = this.a;
        debVar.getLocationOnScreen(iArr);
        wr6 wr6Var = bbbVar.m0;
        if (wr6Var == null) {
            wr6Var = null;
        }
        r33Var.p(bbbVar.Q, this.x, wr6Var);
        float rotation = r33Var.getRotation();
        c43 c43Var = this.h;
        c43Var.setRotation(rotation);
        un unVar = this.b;
        if (wr6Var != null) {
            c43Var.b(wr6Var.d);
            if (wr6Var.k != 0) {
                z = true;
            } else {
                z = false;
            }
            c43Var.setRotated(z);
            c43Var.setMirrored(wr6Var.l);
            unVar.g(wr6Var.l, false);
        } else {
            c43Var.b(0.0f);
            c43Var.setRotated(false);
            c43Var.setMirrored(false);
            unVar.getClass();
            unVar.f(false, 0.0f);
        }
        r33Var.r(false);
        this.c.f(true, d43Var.i);
        t33 t33Var = this.d;
        t33Var.setVisibility(0);
        t33Var.invalidate();
        debVar.setCropEditorDrawing(this);
    }
}
