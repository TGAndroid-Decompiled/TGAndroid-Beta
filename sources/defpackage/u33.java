package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class u33 extends FrameLayout {
    public boolean E;
    public final ydb a;
    public final lm b;
    public final lm c;
    public final t33 d;
    public final FrameLayout e;
    public final r33 f;
    public final c43 h;
    public final FrameLayout n;
    public float r;
    public final int[] s;
    public final int[] w;
    public final d43 x;
    public rab y;

    public u33(Context context, ydb ydbVar) {
        super(context);
        this.r = 0.0f;
        this.s = new int[2];
        this.w = new int[2];
        this.x = new Object();
        this.a = ydbVar;
        t33 t33Var = new t33(this, context);
        this.d = t33Var;
        t43 t43Var = t43.h;
        this.b = new lm(t33Var, 0L, 320L, t43Var);
        this.c = new lm(this, 0L, 360L, t43Var);
        r33 r33Var = new r33(this, context, (byte) 0);
        this.f = r33Var;
        r33Var.setListener(new wbd(this, (byte) 23));
        addView(r33Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, que.e(-1, -1, 119));
        c43 c43Var = new c43(context);
        this.h = c43Var;
        c43Var.setListener(new s33(this, (byte) 0));
        frameLayout.addView(c43Var, que.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout.addView(frameLayout2, que.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        ks2.t(textView, 1, 14.0f);
        textView.setBackground(pqb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(sc6.M0(2131752562, null));
        textView.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView, que.e(-2, -1, 115));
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
                        ((udb) u33Var).F.l0(-1, false, true);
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
                        rab rabVar = u33Var.y;
                        if (rabVar != null) {
                            rabVar.m0 = new jp6();
                            u33Var.f.a(u33Var.y.m0);
                            rab rabVar2 = u33Var.y;
                            rabVar2.m0.z = rabVar2.Q;
                        }
                        ((udb) u33Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setBackground(pqb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(sc6.M0(2131751653, null));
        textView2.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView2, que.e(-2, -1, 113));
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
                        ((udb) u33Var).F.l0(-1, false, true);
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
                        rab rabVar = u33Var.y;
                        if (rabVar != null) {
                            rabVar.m0 = new jp6();
                            u33Var.f.a(u33Var.y.m0);
                            rab rabVar2 = u33Var.y;
                            rabVar2.m0.z = rabVar2.Q;
                        }
                        ((udb) u33Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(gl.o());
        textView3.setBackground(pqb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(sc6.M0(2131744334, null));
        textView3.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView3, que.e(-2, -1, 117));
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
                        ((udb) u33Var).F.l0(-1, false, true);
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
                        rab rabVar = u33Var.y;
                        if (rabVar != null) {
                            rabVar.m0 = new jp6();
                            u33Var.f.a(u33Var.y.m0);
                            rab rabVar2 = u33Var.y;
                            rabVar2.m0.z = rabVar2.Q;
                        }
                        ((udb) u33Var).F.l0(-1, false, true);
                        return;
                }
            }
        });
    }

    public int getCurrentHeight() {
        rab rabVar = this.y;
        if (rabVar == null) {
            return 1;
        }
        int i = rabVar.Q;
        ydb ydbVar = this.a;
        if (i != 90 && i != 270) {
            return ydbVar.getContentHeight();
        }
        return ydbVar.getContentWidth();
    }

    public int getCurrentWidth() {
        rab rabVar = this.y;
        if (rabVar == null) {
            return 1;
        }
        int i = rabVar.Q;
        ydb ydbVar = this.a;
        if (i != 90 && i != 270) {
            return ydbVar.getContentWidth();
        }
        return ydbVar.getContentHeight();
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

    public void setEntry(rab rabVar) {
        d43 d43Var;
        boolean z;
        if (rabVar == null) {
            return;
        }
        this.y = rabVar;
        this.E = false;
        r33 r33Var = this.f;
        r33Var.K = true;
        getLocationOnScreen(this.s);
        int[] iArr = this.w;
        ydb ydbVar = this.a;
        ydbVar.getLocationOnScreen(iArr);
        jp6 jp6Var = rabVar.m0;
        if (jp6Var == null) {
            jp6Var = null;
        }
        r33Var.p(rabVar.Q, this.x, jp6Var);
        float rotation = r33Var.getRotation();
        c43 c43Var = this.h;
        c43Var.setRotation(rotation);
        lm lmVar = this.b;
        if (jp6Var != null) {
            c43Var.b(jp6Var.d);
            if (jp6Var.k != 0) {
                z = true;
            } else {
                z = false;
            }
            c43Var.setRotated(z);
            c43Var.setMirrored(jp6Var.l);
            lmVar.f(jp6Var.l, false);
        } else {
            c43Var.b(0.0f);
            c43Var.setRotated(false);
            c43Var.setMirrored(false);
            lmVar.getClass();
            lmVar.e(false, 0.0f);
        }
        r33Var.r(false);
        this.c.e(true, d43Var.i);
        t33 t33Var = this.d;
        t33Var.setVisibility(0);
        t33Var.invalidate();
        ydbVar.setCropEditorDrawing(this);
    }
}
