package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class n83 extends FrameLayout {
    public boolean H;
    public final ivb a;
    public final io b;
    public final io c;
    public final m83 d;
    public final FrameLayout e;
    public final k83 f;
    public final v83 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final w83 x;
    public bsb y;

    public n83(Context context, ivb ivbVar) {
        super(context);
        this.r = 0.0f;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new Object();
        this.a = ivbVar;
        m83 m83Var = new m83(this, context);
        this.d = m83Var;
        m93 m93Var = m93.h;
        this.b = new io(m83Var, 0L, 320L, m93Var);
        this.c = new io(this, 0L, 360L, m93Var);
        k83 k83Var = new k83(this, context, (byte) 0);
        this.f = k83Var;
        k83Var.setListener(new fxd(this, (byte) 23));
        addView(k83Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, mgf.e(-1, -1, 119));
        v83 v83Var = new v83(context);
        this.h = v83Var;
        v83Var.setListener(new l83(this, (byte) 0));
        frameLayout.addView(v83Var, mgf.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, mgf.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        ax2.t(textView, 1, 14.0f);
        textView.setBackground(l8c.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(xo6.M0(2131752532, null));
        textView.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        frameLayout2.addView(textView, mgf.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final n83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n83 n83Var = this.b;
                switch (b) {
                    case 0:
                        ((evb) n83Var).I.l0(-1, false, true);
                        return;
                    case 1:
                        n83Var.f.l(true);
                        v83 v83Var2 = n83Var.h;
                        v83Var2.setRotated(false);
                        v83Var2.setMirrored(false);
                        v83Var2.b(0.0f);
                        n83Var.d.invalidate();
                        return;
                    default:
                        bsb bsbVar = n83Var.y;
                        if (bsbVar != null) {
                            bsbVar.m0 = new s17();
                            n83Var.f.a(n83Var.y.m0);
                            bsb bsbVar2 = n83Var.y;
                            bsbVar2.m0.z = bsbVar2.Q;
                        }
                        ((evb) n83Var).I.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setBackground(l8c.d0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(xo6.M0(2131751619, null));
        textView2.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        frameLayout2.addView(textView2, mgf.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final n83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n83 n83Var = this.b;
                switch (b) {
                    case 0:
                        ((evb) n83Var).I.l0(-1, false, true);
                        return;
                    case 1:
                        n83Var.f.l(true);
                        v83 v83Var2 = n83Var.h;
                        v83Var2.setRotated(false);
                        v83Var2.setMirrored(false);
                        v83Var2.b(0.0f);
                        n83Var.d.invalidate();
                        return;
                    default:
                        bsb bsbVar = n83Var.y;
                        if (bsbVar != null) {
                            bsbVar.m0 = new s17();
                            n83Var.f.a(n83Var.y.m0);
                            bsb bsbVar2 = n83Var.y;
                            bsbVar2.m0.z = bsbVar2.Q;
                        }
                        ((evb) n83Var).I.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cn.o());
        textView3.setBackground(l8c.d0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(xo6.M0(2131744135, null));
        textView3.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        frameLayout2.addView(textView3, mgf.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final n83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                n83 n83Var = this.b;
                switch (b) {
                    case 0:
                        ((evb) n83Var).I.l0(-1, false, true);
                        return;
                    case 1:
                        n83Var.f.l(true);
                        v83 v83Var2 = n83Var.h;
                        v83Var2.setRotated(false);
                        v83Var2.setMirrored(false);
                        v83Var2.b(0.0f);
                        n83Var.d.invalidate();
                        return;
                    default:
                        bsb bsbVar = n83Var.y;
                        if (bsbVar != null) {
                            bsbVar.m0 = new s17();
                            n83Var.f.a(n83Var.y.m0);
                            bsb bsbVar2 = n83Var.y;
                            bsbVar2.m0.z = bsbVar2.Q;
                        }
                        ((evb) n83Var).I.l0(-1, false, true);
                        return;
                }
            }
        });
    }

    public int getCurrentHeight() {
        bsb bsbVar = this.y;
        if (bsbVar == null) {
            return 1;
        }
        int i = bsbVar.Q;
        ivb ivbVar = this.a;
        if (i != 90 && i != 270) {
            return ivbVar.getContentHeight();
        }
        return ivbVar.getContentWidth();
    }

    public int getCurrentWidth() {
        bsb bsbVar = this.y;
        if (bsbVar == null) {
            return 1;
        }
        int i = bsbVar.Q;
        ivb ivbVar = this.a;
        if (i != 90 && i != 270) {
            return ivbVar.getContentWidth();
        }
        return ivbVar.getContentHeight();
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
        m83 m83Var = this.d;
        m83Var.setAlpha(f);
        m83Var.invalidate();
        k83 k83Var = this.f;
        CropAreaView cropAreaView = k83Var.a;
        CropAreaView cropAreaView2 = k83Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(bsb bsbVar) {
        w83 w83Var;
        boolean z;
        if (bsbVar == null) {
            return;
        }
        this.y = bsbVar;
        this.H = false;
        k83 k83Var = this.f;
        k83Var.N = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        ivb ivbVar = this.a;
        ivbVar.getLocationOnScreen(iArr);
        s17 s17Var = bsbVar.m0;
        if (s17Var == null) {
            s17Var = null;
        }
        k83Var.p(bsbVar.Q, this.x, s17Var);
        float rotation = k83Var.getRotation();
        v83 v83Var = this.h;
        v83Var.setRotation(rotation);
        io ioVar = this.b;
        if (s17Var != null) {
            v83Var.b(s17Var.d);
            if (s17Var.k != 0) {
                z = true;
            } else {
                z = false;
            }
            v83Var.setRotated(z);
            v83Var.setMirrored(s17Var.l);
            ioVar.g(s17Var.l, false);
        } else {
            v83Var.b(0.0f);
            v83Var.setRotated(false);
            v83Var.setMirrored(false);
            ioVar.getClass();
            ioVar.f(false, 0.0f);
        }
        k83Var.r(false);
        this.c.f(true, w83Var.i);
        m83 m83Var = this.d;
        m83Var.setVisibility(0);
        m83Var.invalidate();
        ivbVar.setCropEditorDrawing(this);
    }
}
