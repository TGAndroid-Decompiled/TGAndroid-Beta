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
public abstract class u6a extends Dialog {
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
    public final y6a Q;
    public final h6a a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final n6a f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final b66 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public ly0 x;
    public boolean y;

    public u6a(y6a y6aVar, Context context, n6a n6aVar, View view, h6a h6aVar, stb stbVar) {
        super(context);
        boolean z;
        er5 b;
        String str;
        ColorFilter colorFilter;
        this.Q = y6aVar;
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
        this.a = h6aVar;
        this.f = n6aVar;
        this.h = view;
        final n5a n5aVar = (n5a) this;
        b66 b66Var = new b66((byte) 21, context, n5aVar);
        this.s = b66Var;
        setContentView(b66Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new yv8((byte) 4, context, n5aVar), sye.t(160, 160, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232585, 0, stbVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, sye.t(-2, -2, 17, 0, 0, 0, 0));
        r7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, qf6.M0(2131745245, null), false, stbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                n5a n5aVar2 = n5aVar;
                switch (b2) {
                    case 0:
                        n5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        n5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        n5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        n5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, qf6.M0(2131745243, null), false, stbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                n5a n5aVar2 = n5aVar;
                switch (b2) {
                    case 0:
                        n5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        n5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        n5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        n5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, qf6.M0(2131745242, null), false, stbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                n5a n5aVar2 = n5aVar;
                switch (b2) {
                    case 0:
                        n5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        n5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        n5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        n5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, qf6.M0(2131745244, null), false, stbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                n5a n5aVar2 = n5aVar;
                switch (b2) {
                    case 0:
                        n5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        n5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        n5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        n5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, qf6.M0(2131745240, null), false, stbVar).setOnClickListener(new w29(n5aVar, context, (byte) 7));
        b66Var.addView(linearLayout, sye.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            b66Var.setOnApplyWindowInsetsListener(new gt(n5aVar));
            attributes.flags |= 1024;
            z = true;
            b66Var.setFitsSystemWindows(true);
            b66Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        h6aVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.p0(b66Var);
        imageReceiver.m0(7);
        TLRPC.Document document = h6aVar.d;
        if (document == null) {
            Drawable drawable = h6aVar.F;
            if (drawable instanceof em) {
                document = ((em) drawable).e;
            }
        }
        if (document != null) {
            cmb d = nr3.d(document.thumbs, wtb.m6, 0.2f, false);
            TLRPC.PhotoSize x = qe4.x(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = er5.b(document);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && u87.L2(document, false)) {
                    d.e = 512;
                    d.f = 512;
                }
                b = er5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.Y(b, str, er5.c(x, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((h6aVar.F instanceof em) && (u87.C4(document2) || ((em) h6aVar.F).c())) {
                if (!u87.C4(document2)) {
                    em emVar = (em) h6aVar.F;
                    SparseArray sparseArray = em.r;
                    if (emVar == null || !emVar.k()) {
                        colorFilter = wtb.n0(stbVar);
                        imageReceiver.p1 = colorFilter;
                    }
                }
                colorFilter = y6aVar.l1;
                imageReceiver.p1 = colorFilter;
            }
        }
        h6aVar.getLocationOnScreen(iArr);
        rect.left = h6aVar.getPaddingLeft() + iArr[0];
        rect.top = h6aVar.getPaddingTop() + iArr[1];
        rect.right = (h6aVar.getWidth() + iArr[0]) - h6aVar.getPaddingRight();
        rect.bottom = (h6aVar.getHeight() + iArr[1]) - h6aVar.getPaddingBottom();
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
        ofFloat.addUpdateListener(new p89(this, (byte) 23));
        this.O.addListener(new t6a((byte) 0, this, z));
        ValueAnimator valueAnimator2 = this.O;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.O.setInterpolator(k63.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.O.setInterpolator(k63.g);
        }
        this.O.start();
    }

    public final void b(final boolean z, r6a r6aVar, final r6a r6aVar2, final boolean z2) {
        float f;
        h6a h6aVar = this.a;
        if (h6aVar == null) {
            if (r6aVar != null) {
                r6aVar.run();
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
            h6aVar.b = true;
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
                r6a r6aVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                u6a u6aVar = u6a.this;
                u6aVar.J = floatValue;
                pl.Y1(u6aVar.c, u6aVar.d, floatValue, u6aVar.e);
                u6aVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    u6aVar.w.setAlpha(u6aVar.J);
                }
                if (u6aVar.J < 0.025f && !z3) {
                    if (z2) {
                        u6aVar.a.b = false;
                        u6aVar.Q.i0.invalidate();
                    }
                    es7.e().k(es7.k1, 4);
                }
                if (u6aVar.J < 0.5f && !z3 && (r6aVar3 = r6aVar2) != null) {
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        r6aVar3.run();
                    }
                }
            }
        });
        this.L.addListener(new s6a(this, z, r6aVar2, zArr, z2, r6aVar));
        this.L.setDuration(420L);
        this.L.setInterpolator(k63.h);
        this.L.start();
    }

    public final void c(java.lang.Integer r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u6a.c(java.lang.Integer):void");
    }

    public final void d(Integer num) {
        n6a n6aVar;
        n5a n5aVar = (n5a) this;
        if (num != null && (n6aVar = n5aVar.T.e.V1) != null) {
            n6aVar.run();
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
        canvas.drawColor(wtb.w0(null, wtb.d6, false));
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
        es7.e().k(es7.j1, 4);
        b(true, null, null, true);
        a(true);
    }
}
