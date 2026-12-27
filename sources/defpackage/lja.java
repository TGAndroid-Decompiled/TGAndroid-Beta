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
public abstract class lja extends Dialog {
    public final int H;
    public final int I;
    public final int J;
    public final int[] K;
    public boolean L;
    public float M;
    public boolean N;
    public ValueAnimator O;
    public float P;
    public boolean Q;
    public ValueAnimator R;
    public boolean S;
    public final pja T;
    public final zia a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final fja f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final af6 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public d01 x;
    public boolean y;

    public lja(pja pjaVar, Context context, fja fjaVar, View view, zia ziaVar, krd krdVar) {
        super(context);
        boolean z;
        oz5 b;
        String str;
        ColorFilter colorFilter;
        this.T = pjaVar;
        Rect rect = new Rect();
        this.c = rect;
        Rect rect2 = new Rect();
        this.d = rect2;
        Rect rect3 = new Rect();
        this.e = rect3;
        int[] iArr = new int[2];
        this.K = iArr;
        this.L = false;
        this.S = false;
        this.a = ziaVar;
        this.f = fjaVar;
        this.h = view;
        final fia fiaVar = (fia) this;
        af6 af6Var = new af6((byte) 21, context, fiaVar);
        this.s = af6Var;
        setContentView(af6Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new u79((byte) 5, context, fiaVar), tzg.t(160, 160, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232596, 0, krdVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, tzg.t(-2, -2, 17, 0, 0, 0, 0));
        t7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, qo6.M0(2131745088, null), false, krdVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                fia fiaVar2 = fiaVar;
                switch (b2) {
                    case 0:
                        fiaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        fiaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        fiaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        fiaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, qo6.M0(2131745086, null), false, krdVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                fia fiaVar2 = fiaVar;
                switch (b2) {
                    case 0:
                        fiaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        fiaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        fiaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        fiaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, qo6.M0(2131745085, null), false, krdVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                fia fiaVar2 = fiaVar;
                switch (b2) {
                    case 0:
                        fiaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        fiaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        fiaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        fiaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, qo6.M0(2131745087, null), false, krdVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                fia fiaVar2 = fiaVar;
                switch (b2) {
                    case 0:
                        fiaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        fiaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        fiaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        fiaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, qo6.M0(2131745083, null), false, krdVar).setOnClickListener(new n69(fiaVar, context, (byte) 9));
        af6Var.addView(linearLayout, tzg.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            af6Var.setOnApplyWindowInsetsListener(new tu(fiaVar));
            attributes.flags |= 1024;
            z = true;
            af6Var.setFitsSystemWindows(true);
            af6Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        ziaVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.o0(af6Var);
        imageReceiver.l0(7);
        TLRPC.Document document = ziaVar.d;
        if (document == null) {
            Drawable drawable = ziaVar.H;
            if (drawable instanceof pn) {
                document = ((pn) drawable).e;
            }
        }
        if (document != null) {
            j0c d = bw3.d(document.thumbs, ord.g6, 0.2f, false);
            TLRPC.PhotoSize y = hk4.y(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = oz5.b(document);
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && vh7.U2(document, false)) {
                    d.d = 512;
                    d.e = 512;
                }
                b = oz5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.X(b, str, oz5.c(y, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((ziaVar.H instanceof pn) && (vh7.N4(document2) || ((pn) ziaVar.H).c())) {
                if (!vh7.N4(document2)) {
                    pn pnVar = (pn) ziaVar.H;
                    SparseArray sparseArray = pn.r;
                    if (pnVar == null || !pnVar.k()) {
                        colorFilter = ord.m0(krdVar);
                        imageReceiver.r1 = colorFilter;
                    }
                }
                colorFilter = pjaVar.o1;
                imageReceiver.r1 = colorFilter;
            }
        }
        ziaVar.getLocationOnScreen(iArr);
        rect.left = ziaVar.getPaddingLeft() + iArr[0];
        rect.top = ziaVar.getPaddingTop() + iArr[1];
        rect.right = (ziaVar.getWidth() + iArr[0]) - ziaVar.getPaddingRight();
        rect.bottom = (ziaVar.getHeight() + iArr[1]) - ziaVar.getPaddingBottom();
        an.a2(rect, rect2, this.M, rect3);
        view.getLocationOnScreen(iArr);
        this.H = iArr[0];
        int i = iArr[1];
        this.I = i;
        this.J = view.getHeight() + i;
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
        ValueAnimator valueAnimator = this.R;
        if (valueAnimator != null) {
            if (this.Q == z) {
                return;
            }
            valueAnimator.cancel();
        }
        this.Q = z;
        float f2 = this.P;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.R = ofFloat;
        ofFloat.addUpdateListener(new fga(this, (byte) 3));
        this.R.addListener(new pp4((byte) 28, this, z));
        ValueAnimator valueAnimator2 = this.R;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.R.setInterpolator(d93.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.R.setInterpolator(d93.g);
        }
        this.R.start();
    }

    public final void b(final boolean z, jja jjaVar, final jja jjaVar2, final boolean z2) {
        float f;
        zia ziaVar = this.a;
        if (ziaVar == null) {
            if (jjaVar != null) {
                jjaVar.run();
                return;
            }
            return;
        }
        ValueAnimator valueAnimator = this.O;
        if (valueAnimator != null) {
            if (this.N == z) {
                return;
            }
            valueAnimator.cancel();
        }
        this.N = z;
        if (z) {
            ziaVar.b = true;
        }
        final boolean[] zArr = new boolean[1];
        float f2 = this.M;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.O = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                jja jjaVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                lja ljaVar = lja.this;
                ljaVar.M = floatValue;
                an.a2(ljaVar.c, ljaVar.d, floatValue, ljaVar.e);
                ljaVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    ljaVar.w.setAlpha(ljaVar.M);
                }
                if (ljaVar.M < 0.025f && !z3) {
                    if (z2) {
                        ljaVar.a.b = false;
                        ljaVar.T.l0.invalidate();
                    }
                    e38.e().k(e38.m1, 4);
                }
                if (ljaVar.M < 0.5f && !z3 && (jjaVar3 = jjaVar2) != null) {
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        jjaVar3.run();
                    }
                }
            }
        });
        this.O.addListener(new kja(this, z, jjaVar2, zArr, z2, jjaVar));
        this.O.setDuration(420L);
        this.O.setInterpolator(d93.h);
        this.O.start();
    }

    public final void c(java.lang.Integer r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lja.c(java.lang.Integer):void");
    }

    public final void d(Integer num) {
        fja fjaVar;
        fia fiaVar = (fia) this;
        if (num != null && (fjaVar = fiaVar.W.e.Y1) != null) {
            fjaVar.run();
        }
        try {
            super.dismiss();
        } catch (Exception unused) {
        }
    }

    @Override
    public void dismiss() {
        if (this.S) {
            return;
        }
        c(null);
        this.S = true;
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
        canvas.drawColor(ord.v0(null, ord.X5, false));
        decorView.draw(canvas);
        if (activity instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) activity;
            if (launchActivity.O().getLastFragment().getVisibleDialog() != null) {
                launchActivity.O().getLastFragment().getVisibleDialog().getWindow().getDecorView().draw(canvas);
            }
        }
        View view = this.h;
        if (view != null) {
            view.getLocationOnScreen(this.K);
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
        e38.e().k(e38.l1, 4);
        b(true, null, null, true);
        a(true);
    }
}
