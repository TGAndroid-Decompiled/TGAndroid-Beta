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
public abstract class iaa extends Dialog {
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
    public final maa Q;
    public final u9a a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final aaa f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final s86 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public vy0 x;
    public boolean y;

    public iaa(maa maaVar, Context context, aaa aaaVar, View view, u9a u9aVar, yxb yxbVar) {
        super(context);
        boolean z;
        st5 b;
        String str;
        ColorFilter colorFilter;
        this.Q = maaVar;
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
        this.a = u9aVar;
        this.f = aaaVar;
        this.h = view;
        final a9a a9aVar = (a9a) this;
        s86 s86Var = new s86((byte) 21, context, a9aVar);
        this.s = s86Var;
        setContentView(s86Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new pz8((byte) 5, context, a9aVar), h3f.t(160, 160, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232591, 0, yxbVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, h3f.t(-2, -2, 17, 0, 0, 0, 0));
        t7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, hi6.M0(2131745166, null), false, yxbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                a9a a9aVar2 = a9aVar;
                switch (b2) {
                    case 0:
                        a9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        a9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        a9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        a9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, hi6.M0(2131745164, null), false, yxbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                a9a a9aVar2 = a9aVar;
                switch (b2) {
                    case 0:
                        a9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        a9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        a9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        a9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, hi6.M0(2131745163, null), false, yxbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                a9a a9aVar2 = a9aVar;
                switch (b2) {
                    case 0:
                        a9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        a9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        a9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        a9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, hi6.M0(2131745165, null), false, yxbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                a9a a9aVar2 = a9aVar;
                switch (b2) {
                    case 0:
                        a9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        a9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        a9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        a9aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, hi6.M0(2131745161, null), false, yxbVar).setOnClickListener(new ky8(a9aVar, context, (byte) 9));
        s86Var.addView(linearLayout, h3f.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            s86Var.setOnApplyWindowInsetsListener(new tt(a9aVar));
            attributes.flags |= 1024;
            z = true;
            s86Var.setFitsSystemWindows(true);
            s86Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        u9aVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.p0(s86Var);
        imageReceiver.m0(7);
        TLRPC.Document document = u9aVar.d;
        if (document == null) {
            Drawable drawable = u9aVar.F;
            if (drawable instanceof qm) {
                document = ((qm) drawable).e;
            }
        }
        if (document != null) {
            hqb d = ks3.d(document.thumbs, cyb.g6, 0.2f, false);
            TLRPC.PhotoSize x = wf4.x(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = st5.b(document);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && ab7.M2(document, false)) {
                    d.e = 512;
                    d.f = 512;
                }
                b = st5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.Y(b, str, st5.c(x, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((u9aVar.F instanceof qm) && (ab7.D4(document2) || ((qm) u9aVar.F).c())) {
                if (!ab7.D4(document2)) {
                    qm qmVar = (qm) u9aVar.F;
                    SparseArray sparseArray = qm.r;
                    if (qmVar == null || !qmVar.k()) {
                        colorFilter = cyb.l0(yxbVar);
                        imageReceiver.p1 = colorFilter;
                    }
                }
                colorFilter = maaVar.l1;
                imageReceiver.p1 = colorFilter;
            }
        }
        u9aVar.getLocationOnScreen(iArr);
        rect.left = u9aVar.getPaddingLeft() + iArr[0];
        rect.top = u9aVar.getPaddingTop() + iArr[1];
        rect.right = (u9aVar.getWidth() + iArr[0]) - u9aVar.getPaddingRight();
        rect.bottom = (u9aVar.getHeight() + iArr[1]) - u9aVar.getPaddingBottom();
        bm.Z1(rect, rect2, this.J, rect3);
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
        ofFloat.addUpdateListener(new daa(this, (byte) 0));
        this.O.addListener(new haa((byte) 0, this, z));
        ValueAnimator valueAnimator2 = this.O;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.O.setInterpolator(f73.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.O.setInterpolator(f73.g);
        }
        this.O.start();
    }

    public final void b(final boolean z, faa faaVar, final faa faaVar2, final boolean z2) {
        float f;
        u9a u9aVar = this.a;
        if (u9aVar == null) {
            if (faaVar != null) {
                faaVar.run();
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
            u9aVar.b = true;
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
                faa faaVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                iaa iaaVar = iaa.this;
                iaaVar.J = floatValue;
                bm.Z1(iaaVar.c, iaaVar.d, floatValue, iaaVar.e);
                iaaVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    iaaVar.w.setAlpha(iaaVar.J);
                }
                if (iaaVar.J < 0.025f && !z3) {
                    if (z2) {
                        iaaVar.a.b = false;
                        iaaVar.Q.i0.invalidate();
                    }
                    rv7.e().k(rv7.m1, 4);
                }
                if (iaaVar.J < 0.5f && !z3 && (faaVar3 = faaVar2) != null) {
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        faaVar3.run();
                    }
                }
            }
        });
        this.L.addListener(new gaa(this, z, faaVar2, zArr, z2, faaVar));
        this.L.setDuration(420L);
        this.L.setInterpolator(f73.h);
        this.L.start();
    }

    public final void c(java.lang.Integer r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iaa.c(java.lang.Integer):void");
    }

    public final void d(Integer num) {
        aaa aaaVar;
        a9a a9aVar = (a9a) this;
        if (num != null && (aaaVar = a9aVar.T.e.V1) != null) {
            aaaVar.run();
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
        canvas.drawColor(cyb.v0(null, cyb.X5, false));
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
        rv7.e().k(rv7.l1, 4);
        b(true, null, null, true);
        a(true);
    }
}
