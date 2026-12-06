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
public abstract class n8a extends Dialog {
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
    public final r8a Q;
    public final a8a a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final g8a f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final p66 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public qy0 x;
    public boolean y;

    public n8a(r8a r8aVar, Context context, g8a g8aVar, View view, a8a a8aVar, nvb nvbVar) {
        super(context);
        boolean z;
        sr5 b;
        String str;
        ColorFilter colorFilter;
        this.Q = r8aVar;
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
        this.a = a8aVar;
        this.f = g8aVar;
        this.h = view;
        final g7a g7aVar = (g7a) this;
        p66 p66Var = new p66((byte) 21, context, g7aVar);
        this.s = p66Var;
        setContentView(p66Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new ox8((byte) 5, context, g7aVar), n0f.t(160, 160, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232589, 0, nvbVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, n0f.t(-2, -2, 17, 0, 0, 0, 0));
        t7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fg6.M0(2131745205, null), false, nvbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                g7a g7aVar2 = g7aVar;
                switch (b2) {
                    case 0:
                        g7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        g7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        g7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        g7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fg6.M0(2131745203, null), false, nvbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                g7a g7aVar2 = g7aVar;
                switch (b2) {
                    case 0:
                        g7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        g7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        g7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        g7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fg6.M0(2131745202, null), false, nvbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                g7a g7aVar2 = g7aVar;
                switch (b2) {
                    case 0:
                        g7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        g7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        g7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        g7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fg6.M0(2131745204, null), false, nvbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                g7a g7aVar2 = g7aVar;
                switch (b2) {
                    case 0:
                        g7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        g7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        g7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        g7aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fg6.M0(2131745200, null), false, nvbVar).setOnClickListener(new x39(g7aVar, context, (byte) 8));
        p66Var.addView(linearLayout, n0f.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            p66Var.setOnApplyWindowInsetsListener(new mt(g7aVar));
            attributes.flags |= 1024;
            z = true;
            p66Var.setFitsSystemWindows(true);
            p66Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        a8aVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.p0(p66Var);
        imageReceiver.m0(7);
        TLRPC.Document document = a8aVar.d;
        if (document == null) {
            Drawable drawable = a8aVar.F;
            if (drawable instanceof jm) {
                document = ((jm) drawable).e;
            }
        }
        if (document != null) {
            xnb d = sr3.d(document.thumbs, svb.m6, 0.2f, false);
            TLRPC.PhotoSize x = df4.x(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = sr5.b(document);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && k97.L2(document, false)) {
                    d.e = 512;
                    d.f = 512;
                }
                b = sr5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.Y(b, str, sr5.c(x, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((a8aVar.F instanceof jm) && (k97.C4(document2) || ((jm) a8aVar.F).c())) {
                if (!k97.C4(document2)) {
                    jm jmVar = (jm) a8aVar.F;
                    SparseArray sparseArray = jm.r;
                    if (jmVar == null || !jmVar.k()) {
                        colorFilter = svb.n0(nvbVar);
                        imageReceiver.p1 = colorFilter;
                    }
                }
                colorFilter = r8aVar.l1;
                imageReceiver.p1 = colorFilter;
            }
        }
        a8aVar.getLocationOnScreen(iArr);
        rect.left = a8aVar.getPaddingLeft() + iArr[0];
        rect.top = a8aVar.getPaddingTop() + iArr[1];
        rect.right = (a8aVar.getWidth() + iArr[0]) - a8aVar.getPaddingRight();
        rect.bottom = (a8aVar.getHeight() + iArr[1]) - a8aVar.getPaddingBottom();
        ul.Y1(rect, rect2, this.J, rect3);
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
        ofFloat.addUpdateListener(new n49(this, (byte) 27));
        this.O.addListener(new m8a((byte) 0, this, z));
        ValueAnimator valueAnimator2 = this.O;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.O.setInterpolator(n63.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.O.setInterpolator(n63.g);
        }
        this.O.start();
    }

    public final void b(final boolean z, k8a k8aVar, final k8a k8aVar2, final boolean z2) {
        float f;
        a8a a8aVar = this.a;
        if (a8aVar == null) {
            if (k8aVar != null) {
                k8aVar.run();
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
            a8aVar.b = true;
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
                k8a k8aVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                n8a n8aVar = n8a.this;
                n8aVar.J = floatValue;
                ul.Y1(n8aVar.c, n8aVar.d, floatValue, n8aVar.e);
                n8aVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    n8aVar.w.setAlpha(n8aVar.J);
                }
                if (n8aVar.J < 0.025f && !z3) {
                    if (z2) {
                        n8aVar.a.b = false;
                        n8aVar.Q.i0.invalidate();
                    }
                    yt7.e().k(yt7.m1, 4);
                }
                if (n8aVar.J < 0.5f && !z3 && (k8aVar3 = k8aVar2) != null) {
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        k8aVar3.run();
                    }
                }
            }
        });
        this.L.addListener(new l8a(this, z, k8aVar2, zArr, z2, k8aVar));
        this.L.setDuration(420L);
        this.L.setInterpolator(n63.h);
        this.L.start();
    }

    public final void c(java.lang.Integer r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n8a.c(java.lang.Integer):void");
    }

    public final void d(Integer num) {
        g8a g8aVar;
        g7a g7aVar = (g7a) this;
        if (num != null && (g8aVar = g7aVar.T.e.V1) != null) {
            g8aVar.run();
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
        canvas.drawColor(svb.x0(null, svb.d6, false));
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
        yt7.e().k(yt7.l1, 4);
        b(true, null, null, true);
        a(true);
    }
}
