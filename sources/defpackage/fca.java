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
public abstract class fca extends Dialog {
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
    public final jca Q;
    public final sba a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final yba f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final bm6 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public ry0 x;
    public boolean y;

    public fca(jca jcaVar, Context context, yba ybaVar, View view, sba sbaVar, k0c k0cVar) {
        super(context);
        boolean z;
        gu5 b;
        String str;
        ColorFilter colorFilter;
        this.Q = jcaVar;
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
        this.a = sbaVar;
        this.f = ybaVar;
        this.h = view;
        final yaa yaaVar = (yaa) this;
        bm6 bm6Var = new bm6((byte) 20, context, yaaVar);
        this.s = bm6Var;
        setContentView(bm6Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new g19((byte) 5, context, yaaVar), n6f.t(160, 160, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 0, k0cVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, n6f.t(-2, -2, 17, 0, 0, 0, 0));
        t7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, wi6.M0(2131745116, null), false, k0cVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                yaa yaaVar2 = yaaVar;
                switch (b2) {
                    case 0:
                        yaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        yaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        yaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        yaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, wi6.M0(2131745114, null), false, k0cVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                yaa yaaVar2 = yaaVar;
                switch (b2) {
                    case 0:
                        yaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        yaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        yaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        yaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, wi6.M0(2131745113, null), false, k0cVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                yaa yaaVar2 = yaaVar;
                switch (b2) {
                    case 0:
                        yaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        yaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        yaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        yaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, wi6.M0(2131745115, null), false, k0cVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                yaa yaaVar2 = yaaVar;
                switch (b2) {
                    case 0:
                        yaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        yaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        yaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        yaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, wi6.M0(2131745111, null), false, k0cVar).setOnClickListener(new b09(yaaVar, context, (byte) 9));
        bm6Var.addView(linearLayout, n6f.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            bm6Var.setOnApplyWindowInsetsListener(new tt(yaaVar));
            attributes.flags |= 1024;
            z = true;
            bm6Var.setFitsSystemWindows(true);
            bm6Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        sbaVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.n0(bm6Var);
        imageReceiver.k0(7);
        TLRPC.Document document = sbaVar.d;
        if (document == null) {
            Drawable drawable = sbaVar.E;
            if (drawable instanceof qm) {
                document = ((qm) drawable).e;
            }
        }
        if (document != null) {
            tsb d = os3.d(document.thumbs, p0c.g6, 0.2f, false);
            TLRPC.PhotoSize y = uf4.y(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = gu5.b(document);
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && fc7.Q2(document, false)) {
                    d.d = 512;
                    d.e = 512;
                }
                b = gu5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.W(b, str, gu5.c(y, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((sbaVar.E instanceof qm) && (fc7.L4(document2) || ((qm) sbaVar.E).c())) {
                if (!fc7.L4(document2)) {
                    qm qmVar = (qm) sbaVar.E;
                    SparseArray sparseArray = qm.r;
                    if (qmVar == null || !qmVar.k()) {
                        colorFilter = p0c.m0(k0cVar);
                        imageReceiver.o1 = colorFilter;
                    }
                }
                colorFilter = jcaVar.l1;
                imageReceiver.o1 = colorFilter;
            }
        }
        sbaVar.getLocationOnScreen(iArr);
        rect.left = sbaVar.getPaddingLeft() + iArr[0];
        rect.top = sbaVar.getPaddingTop() + iArr[1];
        rect.right = (sbaVar.getWidth() + iArr[0]) - sbaVar.getPaddingRight();
        rect.bottom = (sbaVar.getHeight() + iArr[1]) - sbaVar.getPaddingBottom();
        bm.a2(rect, rect2, this.J, rect3);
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
        ofFloat.addUpdateListener(new bca(this, (byte) 0));
        this.O.addListener(new xk4((byte) 29, this, z));
        ValueAnimator valueAnimator2 = this.O;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.O.setInterpolator(a73.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.O.setInterpolator(a73.g);
        }
        this.O.start();
    }

    public final void b(final boolean z, dca dcaVar, final dca dcaVar2, final boolean z2) {
        float f;
        sba sbaVar = this.a;
        if (sbaVar == null) {
            if (dcaVar != null) {
                dcaVar.run();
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
            sbaVar.b = true;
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
                dca dcaVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                fca fcaVar = fca.this;
                fcaVar.J = floatValue;
                bm.a2(fcaVar.c, fcaVar.d, floatValue, fcaVar.e);
                fcaVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    fcaVar.w.setAlpha(fcaVar.J);
                }
                if (fcaVar.J < 0.025f && !z3) {
                    if (z2) {
                        fcaVar.a.b = false;
                        fcaVar.Q.i0.invalidate();
                    }
                    xw7.e().k(xw7.m1, 4);
                }
                if (fcaVar.J < 0.5f && !z3 && (dcaVar3 = dcaVar2) != null) {
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        dcaVar3.run();
                    }
                }
            }
        });
        this.L.addListener(new eca(this, z, dcaVar2, zArr, z2, dcaVar));
        this.L.setDuration(420L);
        this.L.setInterpolator(a73.h);
        this.L.start();
    }

    public final void c(java.lang.Integer r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fca.c(java.lang.Integer):void");
    }

    public final void d(Integer num) {
        yba ybaVar;
        yaa yaaVar = (yaa) this;
        if (num != null && (ybaVar = yaaVar.T.e.V1) != null) {
            ybaVar.run();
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
        canvas.drawColor(p0c.v0(null, p0c.X5, false));
        decorView.draw(canvas);
        if (activity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) activity;
            if (launchActivity.O().getLastFragment().getVisibleDialog() != null) {
                launchActivity.O().getLastFragment().getVisibleDialog().getWindow().getDecorView().draw(canvas);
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
        xw7.e().k(xw7.l1, 4);
        b(true, null, null, true);
        a(true);
    }
}
