package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class l83 extends FrameLayout {
    public boolean H;
    public final jub a;
    public final io b;
    public final io c;
    public final k83 d;
    public final FrameLayout e;
    public final i83 f;
    public final t83 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final u83 x;
    public crb y;

    public l83(Context context, jub jubVar) {
        super(context);
        this.r = 0.0f;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new Object();
        this.a = jubVar;
        k83 k83Var = new k83(this, context);
        this.d = k83Var;
        k93 k93Var = k93.h;
        this.b = new io(k83Var, 0L, 320L, k93Var);
        this.c = new io(this, 0L, 360L, k93Var);
        i83 i83Var = new i83(this, context, (byte) 0);
        this.f = i83Var;
        i83Var.setListener(new wvd(this, (byte) 23));
        addView(i83Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, eff.e(-1, -1, 119));
        t83 t83Var = new t83(context);
        this.h = t83Var;
        t83Var.setListener(new j83(this, (byte) 0));
        frameLayout.addView(t83Var, eff.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, eff.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        yw2.t(textView, 1, 14.0f);
        textView.setBackground(d7c.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(uo6.M0(2131752532, null));
        textView.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        frameLayout2.addView(textView, eff.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final l83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l83 l83Var = this.b;
                switch (b) {
                    case 0:
                        ((fub) l83Var).I.l0(-1, false, true);
                        return;
                    case 1:
                        l83Var.f.l(true);
                        t83 t83Var2 = l83Var.h;
                        t83Var2.setRotated(false);
                        t83Var2.setMirrored(false);
                        t83Var2.b(0.0f);
                        l83Var.d.invalidate();
                        return;
                    default:
                        crb crbVar = l83Var.y;
                        if (crbVar != null) {
                            crbVar.m0 = new d17();
                            l83Var.f.a(l83Var.y.m0);
                            crb crbVar2 = l83Var.y;
                            crbVar2.m0.z = crbVar2.Q;
                        }
                        ((fub) l83Var).I.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setBackground(d7c.d0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(uo6.M0(2131751619, null));
        textView2.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        frameLayout2.addView(textView2, eff.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final l83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l83 l83Var = this.b;
                switch (b) {
                    case 0:
                        ((fub) l83Var).I.l0(-1, false, true);
                        return;
                    case 1:
                        l83Var.f.l(true);
                        t83 t83Var2 = l83Var.h;
                        t83Var2.setRotated(false);
                        t83Var2.setMirrored(false);
                        t83Var2.b(0.0f);
                        l83Var.d.invalidate();
                        return;
                    default:
                        crb crbVar = l83Var.y;
                        if (crbVar != null) {
                            crbVar.m0 = new d17();
                            l83Var.f.a(l83Var.y.m0);
                            crb crbVar2 = l83Var.y;
                            crbVar2.m0.z = crbVar2.Q;
                        }
                        ((fub) l83Var).I.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cn.o());
        textView3.setBackground(d7c.d0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(uo6.M0(2131744138, null));
        textView3.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        frameLayout2.addView(textView3, eff.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final l83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l83 l83Var = this.b;
                switch (b) {
                    case 0:
                        ((fub) l83Var).I.l0(-1, false, true);
                        return;
                    case 1:
                        l83Var.f.l(true);
                        t83 t83Var2 = l83Var.h;
                        t83Var2.setRotated(false);
                        t83Var2.setMirrored(false);
                        t83Var2.b(0.0f);
                        l83Var.d.invalidate();
                        return;
                    default:
                        crb crbVar = l83Var.y;
                        if (crbVar != null) {
                            crbVar.m0 = new d17();
                            l83Var.f.a(l83Var.y.m0);
                            crb crbVar2 = l83Var.y;
                            crbVar2.m0.z = crbVar2.Q;
                        }
                        ((fub) l83Var).I.l0(-1, false, true);
                        return;
                }
            }
        });
    }

    public int getCurrentHeight() {
        crb crbVar = this.y;
        if (crbVar == null) {
            return 1;
        }
        int i = crbVar.Q;
        jub jubVar = this.a;
        if (i != 90 && i != 270) {
            return jubVar.getContentHeight();
        }
        return jubVar.getContentWidth();
    }

    public int getCurrentWidth() {
        crb crbVar = this.y;
        if (crbVar == null) {
            return 1;
        }
        int i = crbVar.Q;
        jub jubVar = this.a;
        if (i != 90 && i != 270) {
            return jubVar.getContentWidth();
        }
        return jubVar.getContentHeight();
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
        this.f.setBottomPadding(cn.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        k83 k83Var = this.d;
        k83Var.setAlpha(f);
        k83Var.invalidate();
        i83 i83Var = this.f;
        CropAreaView cropAreaView = i83Var.a;
        CropAreaView cropAreaView2 = i83Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(crb crbVar) {
        u83 u83Var;
        boolean z;
        if (crbVar == null) {
            return;
        }
        this.y = crbVar;
        this.H = false;
        i83 i83Var = this.f;
        i83Var.N = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        jub jubVar = this.a;
        jubVar.getLocationOnScreen(iArr);
        d17 d17Var = crbVar.m0;
        if (d17Var == null) {
            d17Var = null;
        }
        i83Var.p(crbVar.Q, this.x, d17Var);
        float rotation = i83Var.getRotation();
        t83 t83Var = this.h;
        t83Var.setRotation(rotation);
        io ioVar = this.b;
        if (d17Var != null) {
            t83Var.b(d17Var.d);
            if (d17Var.k != 0) {
                z = true;
            } else {
                z = false;
            }
            t83Var.setRotated(z);
            t83Var.setMirrored(d17Var.l);
            ioVar.g(d17Var.l, false);
        } else {
            t83Var.b(0.0f);
            t83Var.setRotated(false);
            t83Var.setMirrored(false);
            ioVar.getClass();
            ioVar.f(false, 0.0f);
        }
        i83Var.r(false);
        this.c.f(true, u83Var.i);
        k83 k83Var = this.d;
        k83Var.setVisibility(0);
        k83Var.invalidate();
        jubVar.setCropEditorDrawing(this);
    }
}
