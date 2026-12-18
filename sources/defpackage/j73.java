package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class j73 extends FrameLayout {
    public boolean H;
    public final gtb a;
    public final hn b;
    public final hn c;
    public final i73 d;
    public final FrameLayout e;
    public final g73 f;
    public final r73 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final s73 x;
    public aqb y;

    public j73(Context context, gtb gtbVar) {
        super(context);
        this.r = 0.0f;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new Object();
        this.a = gtbVar;
        i73 i73Var = new i73(this, context);
        this.d = i73Var;
        i83 i83Var = i83.h;
        this.b = new hn(i73Var, 0L, 320L, i83Var);
        this.c = new hn(this, 0L, 360L, i83Var);
        g73 g73Var = new g73(this, context, (byte) 0);
        this.f = g73Var;
        g73Var.setListener(new sud(this, (byte) 23));
        addView(g73Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, zdf.e(-1, -1, 119));
        r73 r73Var = new r73(context);
        this.h = r73Var;
        r73Var.setListener(new h73(this, (byte) 0));
        frameLayout.addView(r73Var, zdf.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, zdf.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        xv2.t(textView, 1, 14.0f);
        textView.setBackground(j6c.c0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(on6.M0(2131752564, null));
        textView.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        frameLayout2.addView(textView, zdf.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final j73 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j73 j73Var = this.b;
                switch (b) {
                    case 0:
                        ((ctb) j73Var).I.l0(-1, false, true);
                        return;
                    case 1:
                        j73Var.f.l(true);
                        r73 r73Var2 = j73Var.h;
                        r73Var2.setRotated(false);
                        r73Var2.setMirrored(false);
                        r73Var2.b(0.0f);
                        j73Var.d.invalidate();
                        return;
                    default:
                        aqb aqbVar = j73Var.y;
                        if (aqbVar != null) {
                            aqbVar.m0 = new h07();
                            j73Var.f.a(j73Var.y.m0);
                            aqb aqbVar2 = j73Var.y;
                            aqbVar2.m0.z = aqbVar2.Q;
                        }
                        ((ctb) j73Var).I.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        textView2.setBackground(j6c.c0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(on6.M0(2131751655, null));
        textView2.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        frameLayout2.addView(textView2, zdf.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final j73 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j73 j73Var = this.b;
                switch (b) {
                    case 0:
                        ((ctb) j73Var).I.l0(-1, false, true);
                        return;
                    case 1:
                        j73Var.f.l(true);
                        r73 r73Var2 = j73Var.h;
                        r73Var2.setRotated(false);
                        r73Var2.setMirrored(false);
                        r73Var2.b(0.0f);
                        j73Var.d.invalidate();
                        return;
                    default:
                        aqb aqbVar = j73Var.y;
                        if (aqbVar != null) {
                            aqbVar.m0 = new h07();
                            j73Var.f.a(j73Var.y.m0);
                            aqb aqbVar2 = j73Var.y;
                            aqbVar2.m0.z = aqbVar2.Q;
                        }
                        ((ctb) j73Var).I.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cm.o());
        textView3.setBackground(j6c.c0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(on6.M0(2131744209, null));
        textView3.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        frameLayout2.addView(textView3, zdf.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final j73 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j73 j73Var = this.b;
                switch (b) {
                    case 0:
                        ((ctb) j73Var).I.l0(-1, false, true);
                        return;
                    case 1:
                        j73Var.f.l(true);
                        r73 r73Var2 = j73Var.h;
                        r73Var2.setRotated(false);
                        r73Var2.setMirrored(false);
                        r73Var2.b(0.0f);
                        j73Var.d.invalidate();
                        return;
                    default:
                        aqb aqbVar = j73Var.y;
                        if (aqbVar != null) {
                            aqbVar.m0 = new h07();
                            j73Var.f.a(j73Var.y.m0);
                            aqb aqbVar2 = j73Var.y;
                            aqbVar2.m0.z = aqbVar2.Q;
                        }
                        ((ctb) j73Var).I.l0(-1, false, true);
                        return;
                }
            }
        });
    }

    public int getCurrentHeight() {
        aqb aqbVar = this.y;
        if (aqbVar == null) {
            return 1;
        }
        int i = aqbVar.Q;
        gtb gtbVar = this.a;
        if (i != 90 && i != 270) {
            return gtbVar.getContentHeight();
        }
        return gtbVar.getContentWidth();
    }

    public int getCurrentWidth() {
        aqb aqbVar = this.y;
        if (aqbVar == null) {
            return 1;
        }
        int i = aqbVar.Q;
        gtb gtbVar = this.a;
        if (i != 90 && i != 270) {
            return gtbVar.getContentWidth();
        }
        return gtbVar.getContentHeight();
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
        this.f.setBottomPadding(cm.M(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        i73 i73Var = this.d;
        i73Var.setAlpha(f);
        i73Var.invalidate();
        g73 g73Var = this.f;
        CropAreaView cropAreaView = g73Var.a;
        CropAreaView cropAreaView2 = g73Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(aqb aqbVar) {
        s73 s73Var;
        boolean z;
        if (aqbVar == null) {
            return;
        }
        this.y = aqbVar;
        this.H = false;
        g73 g73Var = this.f;
        g73Var.N = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        gtb gtbVar = this.a;
        gtbVar.getLocationOnScreen(iArr);
        h07 h07Var = aqbVar.m0;
        if (h07Var == null) {
            h07Var = null;
        }
        g73Var.p(aqbVar.Q, this.x, h07Var);
        float rotation = g73Var.getRotation();
        r73 r73Var = this.h;
        r73Var.setRotation(rotation);
        hn hnVar = this.b;
        if (h07Var != null) {
            r73Var.b(h07Var.d);
            if (h07Var.k != 0) {
                z = true;
            } else {
                z = false;
            }
            r73Var.setRotated(z);
            r73Var.setMirrored(h07Var.l);
            hnVar.f(h07Var.l, false);
        } else {
            r73Var.b(0.0f);
            r73Var.setRotated(false);
            r73Var.setMirrored(false);
            hnVar.getClass();
            hnVar.e(false, 0.0f);
        }
        g73Var.r(false);
        this.c.e(true, s73Var.i);
        i73 i73Var = this.d;
        i73Var.setVisibility(0);
        i73Var.invalidate();
        gtbVar.setCropEditorDrawing(this);
    }
}
