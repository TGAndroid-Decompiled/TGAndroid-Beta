package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class s43 extends FrameLayout {
    public boolean E;
    public final heb a;
    public final mn b;
    public final mn c;
    public final r43 d;
    public final FrameLayout e;
    public final p43 f;
    public final a53 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final b53 x;
    public zab y;

    public s43(Context context, heb hebVar) {
        super(context);
        this.r = 0.0f;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new Object();
        this.a = hebVar;
        r43 r43Var = new r43(this, context);
        this.d = r43Var;
        r53 r53Var = r53.h;
        this.b = new mn(r43Var, 0L, 320L, r53Var);
        this.c = new mn(this, 0L, 360L, r53Var);
        p43 p43Var = new p43(this, context, (byte) 0);
        this.f = p43Var;
        p43Var.setListener(new jcd(this, (byte) 23));
        addView(p43Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, dve.e(-1, -1, 119));
        a53 a53Var = new a53(context);
        this.h = a53Var;
        a53Var.setListener(new q43(this, (byte) 0));
        frameLayout.addView(a53Var, dve.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, dve.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        ht2.t(textView, 1, 14.0f);
        textView.setBackground(brb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(nd6.M0(2131752538, null));
        textView.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        frameLayout2.addView(textView, dve.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final s43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                s43 s43Var = this.b;
                switch (b) {
                    case 0:
                        ((deb) s43Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        s43Var.f.l(true);
                        a53 a53Var2 = s43Var.h;
                        a53Var2.setRotated(false);
                        a53Var2.setMirrored(false);
                        a53Var2.b(0.0f);
                        s43Var.d.invalidate();
                        return;
                    default:
                        zab zabVar = s43Var.y;
                        if (zabVar != null) {
                            zabVar.m0 = new dq6();
                            s43Var.f.a(s43Var.y.m0);
                            zab zabVar2 = s43Var.y;
                            zabVar2.m0.z = zabVar2.Q;
                        }
                        ((deb) s43Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hm.o());
        textView2.setBackground(brb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(nd6.M0(2131751629, null));
        textView2.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        frameLayout2.addView(textView2, dve.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final s43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                s43 s43Var = this.b;
                switch (b) {
                    case 0:
                        ((deb) s43Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        s43Var.f.l(true);
                        a53 a53Var2 = s43Var.h;
                        a53Var2.setRotated(false);
                        a53Var2.setMirrored(false);
                        a53Var2.b(0.0f);
                        s43Var.d.invalidate();
                        return;
                    default:
                        zab zabVar = s43Var.y;
                        if (zabVar != null) {
                            zabVar.m0 = new dq6();
                            s43Var.f.a(s43Var.y.m0);
                            zab zabVar2 = s43Var.y;
                            zabVar2.m0.z = zabVar2.Q;
                        }
                        ((deb) s43Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(hm.o());
        textView3.setBackground(brb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(nd6.M0(2131744310, null));
        textView3.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        frameLayout2.addView(textView3, dve.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final s43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                s43 s43Var = this.b;
                switch (b) {
                    case 0:
                        ((deb) s43Var).F.l0(-1, false, true);
                        return;
                    case 1:
                        s43Var.f.l(true);
                        a53 a53Var2 = s43Var.h;
                        a53Var2.setRotated(false);
                        a53Var2.setMirrored(false);
                        a53Var2.b(0.0f);
                        s43Var.d.invalidate();
                        return;
                    default:
                        zab zabVar = s43Var.y;
                        if (zabVar != null) {
                            zabVar.m0 = new dq6();
                            s43Var.f.a(s43Var.y.m0);
                            zab zabVar2 = s43Var.y;
                            zabVar2.m0.z = zabVar2.Q;
                        }
                        ((deb) s43Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
    }

    public int getCurrentHeight() {
        zab zabVar = this.y;
        if (zabVar == null) {
            return 1;
        }
        int i = zabVar.Q;
        heb hebVar = this.a;
        if (i != 90 && i != 270) {
            return hebVar.getContentHeight();
        }
        return hebVar.getContentWidth();
    }

    public int getCurrentWidth() {
        zab zabVar = this.y;
        if (zabVar == null) {
            return 1;
        }
        int i = zabVar.Q;
        heb hebVar = this.a;
        if (i != 90 && i != 270) {
            return hebVar.getContentWidth();
        }
        return hebVar.getContentHeight();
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
        this.f.setBottomPadding(hm.L(116.0f) + this.e.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.r - f) < 0.001f) {
            return;
        }
        this.r = f;
        r43 r43Var = this.d;
        r43Var.setAlpha(f);
        r43Var.invalidate();
        p43 p43Var = this.f;
        CropAreaView cropAreaView = p43Var.a;
        CropAreaView cropAreaView2 = p43Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
        this.a.invalidate();
    }

    public void setEntry(zab zabVar) {
        b53 b53Var;
        boolean z;
        if (zabVar == null) {
            return;
        }
        this.y = zabVar;
        this.E = false;
        p43 p43Var = this.f;
        p43Var.K = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        heb hebVar = this.a;
        hebVar.getLocationOnScreen(iArr);
        dq6 dq6Var = zabVar.m0;
        if (dq6Var == null) {
            dq6Var = null;
        }
        p43Var.p(zabVar.Q, this.x, dq6Var);
        float rotation = p43Var.getRotation();
        a53 a53Var = this.h;
        a53Var.setRotation(rotation);
        mn mnVar = this.b;
        if (dq6Var != null) {
            a53Var.b(dq6Var.d);
            if (dq6Var.k != 0) {
                z = true;
            } else {
                z = false;
            }
            a53Var.setRotated(z);
            a53Var.setMirrored(dq6Var.l);
            mnVar.f(dq6Var.l, false);
        } else {
            a53Var.b(0.0f);
            a53Var.setRotated(false);
            a53Var.setMirrored(false);
            mnVar.getClass();
            mnVar.e(false, 0.0f);
        }
        p43Var.r(false);
        this.c.e(true, b53Var.i);
        r43 r43Var = this.d;
        r43Var.setVisibility(0);
        r43Var.invalidate();
        hebVar.setCropEditorDrawing(this);
    }
}
