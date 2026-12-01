package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.LaunchActivity;
public abstract class d6a extends Dialog {
    public final int E;
    public final int F;
    public final int G;
    public final int[] H;
    public boolean I;
    public float J;
    public boolean K;
    public ValueAnimator L;
    public float M;
    public boolean N;
    public ValueAnimator O;
    public boolean P;
    public final h6a Q;
    public final q5a a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final w5a f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final g56 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public yx0 x;
    public boolean y;

    public d6a(h6a h6aVar, Context context, w5a w5aVar, View view, q5a q5aVar, ysb ysbVar) {
        super(context);
        boolean z;
        jq5 b;
        String str;
        ColorFilter colorFilter;
        this.Q = h6aVar;
        Rect rect = new Rect();
        this.c = rect;
        Rect rect2 = new Rect();
        this.d = rect2;
        Rect rect3 = new Rect();
        this.e = rect3;
        int[] iArr = new int[2];
        this.H = iArr;
        this.I = false;
        this.P = false;
        this.a = q5aVar;
        this.f = w5aVar;
        this.h = view;
        final w4a w4aVar = (w4a) this;
        g56 g56Var = new g56((byte) 21, context, w4aVar);
        this.s = g56Var;
        setContentView(g56Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new hv8((byte) 4, context, w4aVar), uxe.t(160, 160, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232584, 0, ysbVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, uxe.t(-2, -2, 17, 0, 0, 0, 0));
        r7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ve6.M0(2131745252, null), false, ysbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                w4a w4aVar2 = w4aVar;
                switch (b2) {
                    case 0:
                        w4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        w4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        w4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        w4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ve6.M0(2131745250, null), false, ysbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                w4a w4aVar2 = w4aVar;
                switch (b2) {
                    case 0:
                        w4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        w4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        w4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        w4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ve6.M0(2131745249, null), false, ysbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                w4a w4aVar2 = w4aVar;
                switch (b2) {
                    case 0:
                        w4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        w4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        w4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        w4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ve6.M0(2131745251, null), false, ysbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                w4a w4aVar2 = w4aVar;
                switch (b2) {
                    case 0:
                        w4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        w4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        w4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        w4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ve6.M0(2131745247, null), false, ysbVar).setOnClickListener(new e29(w4aVar, context, (byte) 7));
        g56Var.addView(linearLayout, uxe.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            g56Var.setOnApplyWindowInsetsListener(new ss(w4aVar));
            attributes.flags |= 1024;
            z = true;
            g56Var.setFitsSystemWindows(true);
            g56Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        q5aVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.p0(g56Var);
        imageReceiver.m0(7);
        TLRPC.Document document = q5aVar.d;
        if (document == null) {
            Drawable drawable = q5aVar.F;
            if (drawable instanceof vl) {
                document = ((vl) drawable).e;
            }
        }
        if (document != null) {
            ilb d = sq3.d(document.thumbs, ctb.m6, 0.2f, false);
            TLRPC.PhotoSize x = vd4.x(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = jq5.b(document);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && a87.K2(document, false)) {
                    d.e = 512;
                    d.f = 512;
                }
                b = jq5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.Y(b, str, jq5.c(x, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((q5aVar.F instanceof vl) && (a87.B4(document2) || ((vl) q5aVar.F).c())) {
                if (!a87.B4(document2)) {
                    vl vlVar = (vl) q5aVar.F;
                    SparseArray sparseArray = vl.r;
                    if (vlVar == null || !vlVar.k()) {
                        colorFilter = ctb.n0(ysbVar);
                        imageReceiver.p1 = colorFilter;
                    }
                }
                colorFilter = h6aVar.l1;
                imageReceiver.p1 = colorFilter;
            }
        }
        q5aVar.getLocationOnScreen(iArr);
        rect.left = q5aVar.getPaddingLeft() + iArr[0];
        rect.top = q5aVar.getPaddingTop() + iArr[1];
        rect.right = (q5aVar.getWidth() + iArr[0]) - q5aVar.getPaddingRight();
        rect.bottom = (q5aVar.getHeight() + iArr[1]) - q5aVar.getPaddingBottom();
        gl.X1(rect, rect2, this.J, rect3);
        view.getLocationOnScreen(iArr);
        this.E = iArr[0];
        int i = iArr[1];
        this.F = i;
        this.G = view.getHeight() + i;
    }

    public static WindowInsets e(View view, WindowInsets windowInsets) {
        view.requestLayout();
        if (Build.VERSION.SDK_INT >= 30) {
            return WindowInsets.CONSUMED;
        }
        return windowInsets.consumeSystemWindowInsets();
    }

    public final void a(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            if (this.N == z) {
                return;
            }
            valueAnimator.cancel();
        }
        this.N = z;
        float f2 = this.M;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.O = ofFloat;
        ofFloat.addUpdateListener(new w79(this, (byte) 23));
        this.O.addListener(new c6a((byte) 0, this, z));
        ValueAnimator valueAnimator2 = this.O;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.O.setInterpolator(q53.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.O.setInterpolator(q53.g);
        }
        this.O.start();
    }

    public final void b(final boolean z, a6a a6aVar, final a6a a6aVar2, final boolean z2) {
        float f;
        q5a q5aVar = this.a;
        if (q5aVar == null) {
            if (a6aVar != null) {
                a6aVar.run();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            if (this.K == z) {
                return;
            }
            valueAnimator.cancel();
        }
        this.K = z;
        if (z) {
            q5aVar.b = true;
        }
        final boolean[] zArr = new boolean[1];
        float f2 = this.J;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.L = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                a6a a6aVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                d6a d6aVar = d6a.this;
                d6aVar.J = floatValue;
                gl.X1(d6aVar.c, d6aVar.d, floatValue, d6aVar.e);
                d6aVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    d6aVar.w.setAlpha(d6aVar.J);
                }
                if (d6aVar.J < 0.025f && !z3) {
                    if (z2) {
                        d6aVar.a.b = false;
                        d6aVar.Q.i0.invalidate();
                    }
                    nr7.e().k(nr7.k1, 4);
                }
                if (d6aVar.J < 0.5f && !z3 && (a6aVar3 = a6aVar2) != null) {
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        a6aVar3.run();
                    }
                }
            }
        });
        this.L.addListener(new b6a(this, z, a6aVar2, zArr, z2, a6aVar));
        this.L.setDuration(420L);
        this.L.setInterpolator(q53.h);
        this.L.start();
    }

    public final void c(java.lang.Integer r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d6a.c(java.lang.Integer):void");
    }

    public final void d(Integer num) {
        w5a w5aVar;
        w4a w4aVar = (w4a) this;
        if (num != null && (w5aVar = w4aVar.T.e.V1) != null) {
            w5aVar.run();
        }
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
    }

    @Override
    public void dismiss() {
        if (this.P) {
            return;
        }
        c(null);
        this.P = true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (!dispatchTouchEvent && motionEvent.getAction() == 0) {
            dismiss();
            return false;
        }
        return dispatchTouchEvent;
    }

    public final void f() {
        Activity activity;
        int[] iArr;
        Context context = getContext();
        while (true) {
            if (context instanceof ContextWrapper) {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                activity = null;
                break;
            }
        }
        if (activity == null) {
            return;
        }
        View decorView = activity.getWindow().getDecorView();
        int measuredWidth = (int) (decorView.getMeasuredWidth() / 12.0f);
        int measuredHeight = (int) (decorView.getMeasuredHeight() / 12.0f);
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.scale(0.083333336f, 0.083333336f);
        canvas.drawColor(ctb.w0(null, ctb.d6, false));
        decorView.draw(canvas);
        if (activity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) activity;
            if (launchActivity.N().getLastFragment().getVisibleDialog() != null) {
                launchActivity.N().getLastFragment().getVisibleDialog().getWindow().getDecorView().draw(canvas);
            }
        }
        View view = this.h;
        if (view != null) {
            view.getLocationOnScreen(this.H);
            canvas.save();
            canvas.translate(iArr[0], iArr[1]);
            view.draw(canvas);
            canvas.restore();
        }
        Utilities.stackBlurBitmap(createBitmap, Math.max(10, Math.max(measuredWidth, measuredHeight) / 180));
        this.r = new Paint(1);
        this.n = createBitmap;
    }

    @Override
    public final void show() {
        super.show();
        nr7.e().k(nr7.j1, 4);
        b(true, null, null, true);
        a(true);
    }
}
