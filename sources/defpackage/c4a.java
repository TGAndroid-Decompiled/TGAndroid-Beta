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
public abstract class c4a extends Dialog {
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
    public final g4a Q;
    public final p3a a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final v3a f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final a46 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public my0 x;
    public boolean y;

    public c4a(g4a g4aVar, Context context, v3a v3aVar, View view, p3a p3aVar, wqb wqbVar) {
        super(context);
        boolean z;
        ep5 b;
        String str;
        ColorFilter colorFilter;
        this.Q = g4aVar;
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
        this.a = p3aVar;
        this.f = v3aVar;
        this.h = view;
        final v2a v2aVar = (v2a) this;
        a46 a46Var = new a46((byte) 21, context, v2aVar);
        this.s = a46Var;
        setContentView(a46Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new fi9((byte) 3, context, v2aVar), dve.t(160, 160, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232582, 0, wqbVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, dve.t(-2, -2, 17, 0, 0, 0, 0));
        r7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, nd6.M0(2131745228, null), false, wqbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                v2a v2aVar2 = v2aVar;
                switch (b2) {
                    case 0:
                        v2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        v2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        v2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        v2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, nd6.M0(2131745226, null), false, wqbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                v2a v2aVar2 = v2aVar;
                switch (b2) {
                    case 0:
                        v2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        v2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        v2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        v2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, nd6.M0(2131745225, null), false, wqbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                v2a v2aVar2 = v2aVar;
                switch (b2) {
                    case 0:
                        v2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        v2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        v2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        v2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, nd6.M0(2131745227, null), false, wqbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                v2a v2aVar2 = v2aVar;
                switch (b2) {
                    case 0:
                        v2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        v2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        v2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        v2aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, nd6.M0(2131745223, null), false, wqbVar).setOnClickListener(new y09(v2aVar, context, (byte) 6));
        a46Var.addView(linearLayout, dve.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            a46Var.setOnApplyWindowInsetsListener(new ut(v2aVar));
            attributes.flags |= 1024;
            z = true;
            a46Var.setFitsSystemWindows(true);
            a46Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        p3aVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.p0(a46Var);
        imageReceiver.m0(7);
        TLRPC.Document document = p3aVar.d;
        if (document == null) {
            Drawable drawable = p3aVar.F;
            if (drawable instanceof wm) {
                document = ((wm) drawable).e;
            }
        }
        if (document != null) {
            gjb d = sq3.d(document.thumbs, brb.m6, 0.2f, false);
            TLRPC.PhotoSize w = ad4.w(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = ep5.b(document);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && s67.K2(document, false)) {
                    d.e = 512;
                    d.f = 512;
                }
                b = ep5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.Y(b, str, ep5.c(w, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((p3aVar.F instanceof wm) && (s67.B4(document2) || ((wm) p3aVar.F).c())) {
                if (!s67.B4(document2)) {
                    wm wmVar = (wm) p3aVar.F;
                    SparseArray sparseArray = wm.r;
                    if (wmVar == null || !wmVar.k()) {
                        colorFilter = brb.n0(wqbVar);
                        imageReceiver.p1 = colorFilter;
                    }
                }
                colorFilter = g4aVar.l1;
                imageReceiver.p1 = colorFilter;
            }
        }
        p3aVar.getLocationOnScreen(iArr);
        rect.left = p3aVar.getPaddingLeft() + iArr[0];
        rect.top = p3aVar.getPaddingTop() + iArr[1];
        rect.right = (p3aVar.getWidth() + iArr[0]) - p3aVar.getPaddingRight();
        rect.bottom = (p3aVar.getHeight() + iArr[1]) - p3aVar.getPaddingBottom();
        hm.V1(rect, rect2, this.J, rect3);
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
        ofFloat.addUpdateListener(new o69(this, (byte) 21));
        this.O.addListener(new b4a((byte) 0, this, z));
        ValueAnimator valueAnimator2 = this.O;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.O.setInterpolator(r53.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.O.setInterpolator(r53.g);
        }
        this.O.start();
    }

    public final void b(final boolean z, z3a z3aVar, final z3a z3aVar2, final boolean z2) {
        float f;
        p3a p3aVar = this.a;
        if (p3aVar == null) {
            if (z3aVar != null) {
                z3aVar.run();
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
            p3aVar.b = true;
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
                z3a z3aVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                c4a c4aVar = c4a.this;
                c4aVar.J = floatValue;
                hm.V1(c4aVar.c, c4aVar.d, floatValue, c4aVar.e);
                c4aVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    c4aVar.w.setAlpha(c4aVar.J);
                }
                if (c4aVar.J < 0.025f && !z3) {
                    if (z2) {
                        c4aVar.a.b = false;
                        c4aVar.Q.i0.invalidate();
                    }
                    op7.e().k(op7.k1, 4);
                }
                if (c4aVar.J < 0.5f && !z3 && (z3aVar3 = z3aVar2) != null) {
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        z3aVar3.run();
                    }
                }
            }
        });
        this.L.addListener(new a4a(this, z, z3aVar2, zArr, z2, z3aVar));
        this.L.setDuration(420L);
        this.L.setInterpolator(r53.h);
        this.L.start();
    }

    public final void c(java.lang.Integer r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c4a.c(java.lang.Integer):void");
    }

    public final void d(Integer num) {
        v3a v3aVar;
        v2a v2aVar = (v2a) this;
        if (num != null && (v3aVar = v2aVar.T.e.V1) != null) {
            v3aVar.run();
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
        canvas.drawColor(brb.w0(null, brb.d6, false));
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
        op7.e().k(op7.j1, 4);
        b(true, null, null, true);
        a(true);
    }
}
