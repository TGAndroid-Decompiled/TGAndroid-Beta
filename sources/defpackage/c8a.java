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
public abstract class c8a extends Dialog {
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
    public final g8a Q;
    public final p7a a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final v7a f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final k66 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public ly0 x;
    public boolean y;

    public c8a(g8a g8aVar, Context context, v7a v7aVar, View view, p7a p7aVar, hvb hvbVar) {
        super(context);
        boolean z;
        lr5 b;
        String str;
        ColorFilter colorFilter;
        this.Q = g8aVar;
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
        this.a = p7aVar;
        this.f = v7aVar;
        this.h = view;
        final v6a v6aVar = (v6a) this;
        k66 k66Var = new k66((byte) 21, context, v6aVar);
        this.s = k66Var;
        setContentView(k66Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new fx8((byte) 4, context, v6aVar), j0f.t(160, 160, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232589, 0, hvbVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, j0f.t(-2, -2, 17, 0, 0, 0, 0));
        s7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ag6.M0(2131745204, null), false, hvbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                v6a v6aVar2 = v6aVar;
                switch (b2) {
                    case 0:
                        v6aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        v6aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        v6aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        v6aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ag6.M0(2131745202, null), false, hvbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                v6a v6aVar2 = v6aVar;
                switch (b2) {
                    case 0:
                        v6aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        v6aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        v6aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        v6aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ag6.M0(2131745201, null), false, hvbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                v6a v6aVar2 = v6aVar;
                switch (b2) {
                    case 0:
                        v6aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        v6aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        v6aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        v6aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ag6.M0(2131745203, null), false, hvbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                v6a v6aVar2 = v6aVar;
                switch (b2) {
                    case 0:
                        v6aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        v6aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        v6aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        v6aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        s7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ag6.M0(2131745199, null), false, hvbVar).setOnClickListener(new o39(v6aVar, context, (byte) 8));
        k66Var.addView(linearLayout, j0f.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            k66Var.setOnApplyWindowInsetsListener(new gt(v6aVar));
            attributes.flags |= 1024;
            z = true;
            k66Var.setFitsSystemWindows(true);
            k66Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        p7aVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.p0(k66Var);
        imageReceiver.m0(7);
        TLRPC.Document document = p7aVar.d;
        if (document == null) {
            Drawable drawable = p7aVar.F;
            if (drawable instanceof em) {
                document = ((em) drawable).e;
            }
        }
        if (document != null) {
            pnb d = nr3.d(document.thumbs, lvb.m6, 0.2f, false);
            TLRPC.PhotoSize x = ze4.x(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = lr5.b(document);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && e97.L2(document, false)) {
                    d.e = 512;
                    d.f = 512;
                }
                b = lr5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.Y(b, str, lr5.c(x, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((p7aVar.F instanceof em) && (e97.C4(document2) || ((em) p7aVar.F).c())) {
                if (!e97.C4(document2)) {
                    em emVar = (em) p7aVar.F;
                    SparseArray sparseArray = em.r;
                    if (emVar == null || !emVar.k()) {
                        colorFilter = lvb.n0(hvbVar);
                        imageReceiver.p1 = colorFilter;
                    }
                }
                colorFilter = g8aVar.l1;
                imageReceiver.p1 = colorFilter;
            }
        }
        p7aVar.getLocationOnScreen(iArr);
        rect.left = p7aVar.getPaddingLeft() + iArr[0];
        rect.top = p7aVar.getPaddingTop() + iArr[1];
        rect.right = (p7aVar.getWidth() + iArr[0]) - p7aVar.getPaddingRight();
        rect.bottom = (p7aVar.getHeight() + iArr[1]) - p7aVar.getPaddingBottom();
        pl.Y1(rect, rect2, this.J, rect3);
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
        ofFloat.addUpdateListener(new e49(this, (byte) 27));
        this.O.addListener(new b8a((byte) 0, this, z));
        ValueAnimator valueAnimator2 = this.O;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.O.setInterpolator(j63.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.O.setInterpolator(j63.g);
        }
        this.O.start();
    }

    public final void b(final boolean z, z7a z7aVar, final z7a z7aVar2, final boolean z2) {
        float f;
        p7a p7aVar = this.a;
        if (p7aVar == null) {
            if (z7aVar != null) {
                z7aVar.run();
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
            p7aVar.b = true;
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
                z7a z7aVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                c8a c8aVar = c8a.this;
                c8aVar.J = floatValue;
                pl.Y1(c8aVar.c, c8aVar.d, floatValue, c8aVar.e);
                c8aVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    c8aVar.w.setAlpha(c8aVar.J);
                }
                if (c8aVar.J < 0.025f && !z3) {
                    if (z2) {
                        c8aVar.a.b = false;
                        c8aVar.Q.i0.invalidate();
                    }
                    rt7.e().k(rt7.m1, 4);
                }
                if (c8aVar.J < 0.5f && !z3 && (z7aVar3 = z7aVar2) != null) {
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        z7aVar3.run();
                    }
                }
            }
        });
        this.L.addListener(new a8a(this, z, z7aVar2, zArr, z2, z7aVar));
        this.L.setDuration(420L);
        this.L.setInterpolator(j63.h);
        this.L.start();
    }

    public final void c(java.lang.Integer r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c8a.c(java.lang.Integer):void");
    }

    public final void d(Integer num) {
        v7a v7aVar;
        v6a v6aVar = (v6a) this;
        if (num != null && (v7aVar = v6aVar.T.e.V1) != null) {
            v7aVar.run();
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
        canvas.drawColor(lvb.w0(null, lvb.d6, false));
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
        rt7.e().k(rt7.l1, 4);
        b(true, null, null, true);
        a(true);
    }
}
