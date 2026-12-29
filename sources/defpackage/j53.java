package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class j53 extends FrameLayout {
    public boolean H;
    public final hlb a;
    public final sn b;
    public final sn c;
    public final i53 d;
    public final FrameLayout e;
    public final g53 f;
    public final r53 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final s53 x;
    public fib y;

    public j53(Context context, hlb hlbVar) {
        super(context);
        this.r = 0.0f;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new Object();
        this.a = hlbVar;
        i53 i53Var = new i53(this, context);
        this.d = i53Var;
        i63 i63Var = i63.h;
        this.b = new sn(i53Var, 0L, 320L, i63Var);
        this.c = new sn(this, 0L, 360L, i63Var);
        g53 g53Var = new g53(this, context, (byte) 0);
        this.f = g53Var;
        g53Var.setListener(new oag(this));
        addView(g53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, euh.e(-1, -1, 119));
        r53 r53Var = new r53(context);
        this.h = r53Var;
        r53Var.setListener(new h53(this, (byte) 0));
        frameLayout.addView(r53Var, euh.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, euh.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        eu2.t(textView, 1, 14.0f);
        textView.setBackground(yle.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(fj6.M0(2131752532, null));
        textView.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        frameLayout2.addView(textView, euh.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final j53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j53 j53Var = this.b;
                switch (b) {
                    case 0:
                        ((dlb) j53Var).I.l0(-1, false, true);
                        return;
                    case 1:
                        j53Var.f.l(true);
                        r53 r53Var2 = j53Var.h;
                        r53Var2.setRotated(false);
                        r53Var2.setMirrored(false);
                        r53Var2.b(0.0f);
                        j53Var.d.invalidate();
                        return;
                    default:
                        fib fibVar = j53Var.y;
                        if (fibVar != null) {
                            fibVar.m0 = new tv6();
                            j53Var.f.a(j53Var.y.m0);
                            fib fibVar2 = j53Var.y;
                            fibVar2.m0.z = fibVar2.Q;
                        }
                        ((dlb) j53Var).I.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(nm.o());
        textView2.setBackground(yle.d0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(fj6.M0(2131751619, null));
        textView2.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        frameLayout2.addView(textView2, euh.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final j53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j53 j53Var = this.b;
                switch (b) {
                    case 0:
                        ((dlb) j53Var).I.l0(-1, false, true);
                        return;
                    case 1:
                        j53Var.f.l(true);
                        r53 r53Var2 = j53Var.h;
                        r53Var2.setRotated(false);
                        r53Var2.setMirrored(false);
                        r53Var2.b(0.0f);
                        j53Var.d.invalidate();
                        return;
                    default:
                        fib fibVar = j53Var.y;
                        if (fibVar != null) {
                            fibVar.m0 = new tv6();
                            j53Var.f.a(j53Var.y.m0);
                            fib fibVar2 = j53Var.y;
                            fibVar2.m0.z = fibVar2.Q;
                        }
                        ((dlb) j53Var).I.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(nm.o());
        textView3.setBackground(yle.d0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(fj6.M0(2131744104, null));
        textView3.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        frameLayout2.addView(textView3, euh.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final j53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j53 j53Var = this.b;
                switch (b) {
                    case 0:
                        ((dlb) j53Var).I.l0(-1, false, true);
                        return;
                    case 1:
                        j53Var.f.l(true);
                        r53 r53Var2 = j53Var.h;
                        r53Var2.setRotated(false);
                        r53Var2.setMirrored(false);
                        r53Var2.b(0.0f);
                        j53Var.d.invalidate();
                        return;
                    default:
                        fib fibVar = j53Var.y;
                        if (fibVar != null) {
                            fibVar.m0 = new tv6();
                            j53Var.f.a(j53Var.y.m0);
                            fib fibVar2 = j53Var.y;
                            fibVar2.m0.z = fibVar2.Q;
                        }
                        ((dlb) j53Var).I.l0(-1, false, true);
                        return;
                }
            }
        });
    }

    public int getCurrentHeight() {
        fib fibVar = this.y;
        if (fibVar == null) {
            return 1;
        }
        int i = fibVar.Q;
        hlb hlbVar = this.a;
        if (i != 90 && i != 270) {
            return hlbVar.getContentHeight();
        }
        return hlbVar.getContentWidth();
    }

    public int getCurrentWidth() {
        fib fibVar = this.y;
        if (fibVar == null) {
            return 1;
        }
        int i = fibVar.Q;
        hlb hlbVar = this.a;
        if (i != 90 && i != 270) {
            return hlbVar.getContentWidth();
        }
        return hlbVar.getContentHeight();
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
        this.f.setBottomPadding(nm.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        i53 i53Var = this.d;
        i53Var.setAlpha(f);
        i53Var.invalidate();
        g53 g53Var = this.f;
        CropAreaView cropAreaView = g53Var.a;
        CropAreaView cropAreaView2 = g53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(fib fibVar) {
        s53 s53Var;
        boolean z;
        if (fibVar == null) {
            return;
        }
        this.y = fibVar;
        this.H = false;
        g53 g53Var = this.f;
        g53Var.N = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        hlb hlbVar = this.a;
        hlbVar.getLocationOnScreen(iArr);
        tv6 tv6Var = fibVar.m0;
        if (tv6Var == null) {
            tv6Var = null;
        }
        g53Var.p(fibVar.Q, this.x, tv6Var);
        float rotation = g53Var.getRotation();
        r53 r53Var = this.h;
        r53Var.setRotation(rotation);
        sn snVar = this.b;
        if (tv6Var != null) {
            r53Var.b(tv6Var.d);
            if (tv6Var.k != 0) {
                z = true;
            } else {
                z = false;
            }
            r53Var.setRotated(z);
            r53Var.setMirrored(tv6Var.l);
            snVar.g(tv6Var.l, false);
        } else {
            r53Var.b(0.0f);
            r53Var.setRotated(false);
            r53Var.setMirrored(false);
            snVar.getClass();
            snVar.f(false, 0.0f);
        }
        g53Var.r(false);
        this.c.f(true, s53Var.i);
        i53 i53Var = this.d;
        i53Var.setVisibility(0);
        i53Var.invalidate();
        hlbVar.setCropEditorDrawing(this);
    }
}
