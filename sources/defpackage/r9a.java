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
public abstract class r9a extends Dialog {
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
    public final v9a T;
    public final f9a a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final l9a f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final sx5 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public dz0 x;
    public boolean y;

    public r9a(v9a v9aVar, Context context, l9a l9aVar, View view, f9a f9aVar, wie wieVar) {
        super(context);
        boolean z;
        yt5 b;
        String str;
        ColorFilter colorFilter;
        this.T = v9aVar;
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
        this.a = f9aVar;
        this.f = l9aVar;
        this.h = view;
        final l8a l8aVar = (l8a) this;
        sx5 sx5Var = new sx5((byte) 24, context, l8aVar);
        this.s = sx5Var;
        setContentView(sx5Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new cu8((byte) 6, context, l8aVar), nqh.t(160, 160, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232596, 0, wieVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, nqh.t(-2, -2, 17, 0, 0, 0, 0));
        r7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ki6.M0(2131745088, null), false, wieVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                l8a l8aVar2 = l8aVar;
                switch (b2) {
                    case 0:
                        l8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        l8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        l8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        l8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ki6.M0(2131745086, null), false, wieVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                l8a l8aVar2 = l8aVar;
                switch (b2) {
                    case 0:
                        l8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        l8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        l8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        l8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ki6.M0(2131745085, null), false, wieVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                l8a l8aVar2 = l8aVar;
                switch (b2) {
                    case 0:
                        l8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        l8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        l8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        l8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ki6.M0(2131745087, null), false, wieVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                l8a l8aVar2 = l8aVar;
                switch (b2) {
                    case 0:
                        l8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        l8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        l8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        l8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ki6.M0(2131745083, null), false, wieVar).setOnClickListener(new zx8(l8aVar, context, (byte) 9));
        sx5Var.addView(linearLayout, nqh.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            sx5Var.setOnApplyWindowInsetsListener(new fu(l8aVar));
            attributes.flags |= 1024;
            z = true;
            sx5Var.setFitsSystemWindows(true);
            sx5Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        f9aVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.n0(sx5Var);
        imageReceiver.k0(7);
        TLRPC.Document document = f9aVar.d;
        if (document == null) {
            Drawable drawable = f9aVar.H;
            if (drawable instanceof cn) {
                document = ((cn) drawable).e;
            }
        }
        if (document != null) {
            lob d = at3.d(document.thumbs, aje.g6, 0.2f, false);
            TLRPC.PhotoSize y = og4.y(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = yt5.b(document);
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && xa7.V2(document, false)) {
                    d.d = 512;
                    d.e = 512;
                }
                b = yt5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.W(b, str, yt5.c(y, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((f9aVar.H instanceof cn) && (xa7.O4(document2) || ((cn) f9aVar.H).c())) {
                if (!xa7.O4(document2)) {
                    cn cnVar = (cn) f9aVar.H;
                    SparseArray sparseArray = cn.r;
                    if (cnVar == null || !cnVar.k()) {
                        colorFilter = aje.m0(wieVar);
                        imageReceiver.r1 = colorFilter;
                    }
                }
                colorFilter = v9aVar.o1;
                imageReceiver.r1 = colorFilter;
            }
        }
        f9aVar.getLocationOnScreen(iArr);
        rect.left = f9aVar.getPaddingLeft() + iArr[0];
        rect.top = f9aVar.getPaddingTop() + iArr[1];
        rect.right = (f9aVar.getWidth() + iArr[0]) - f9aVar.getPaddingRight();
        rect.bottom = (f9aVar.getHeight() + iArr[1]) - f9aVar.getPaddingBottom();
        nm.a2(rect, rect2, this.M, rect3);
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
        ofFloat.addUpdateListener(new k6a(this, (byte) 3));
        this.R.addListener(new vl4(this, z, (byte) 28));
        ValueAnimator valueAnimator2 = this.R;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.R.setInterpolator(h63.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.R.setInterpolator(h63.g);
        }
        this.R.start();
    }

    public final void b(final boolean z, p9a p9aVar, final p9a p9aVar2, final boolean z2) {
        float f;
        f9a f9aVar = this.a;
        if (f9aVar == null) {
            if (p9aVar != null) {
                p9aVar.run();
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
            f9aVar.b = true;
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
                p9a p9aVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                r9a r9aVar = r9a.this;
                r9aVar.M = floatValue;
                nm.a2(r9aVar.c, r9aVar.d, floatValue, r9aVar.e);
                r9aVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    r9aVar.w.setAlpha(r9aVar.M);
                }
                if (r9aVar.M < 0.025f && !z3) {
                    if (z2) {
                        r9aVar.a.b = false;
                        r9aVar.T.l0.invalidate();
                    }
                    yv7.e().k(yv7.m1, 4);
                }
                if (r9aVar.M < 0.5f && !z3 && (p9aVar3 = p9aVar2) != null) {
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        p9aVar3.run();
                    }
                }
            }
        });
        this.O.addListener(new q9a(this, z, p9aVar2, zArr, z2, p9aVar));
        this.O.setDuration(420L);
        this.O.setInterpolator(h63.h);
        this.O.start();
    }

    public final void c(java.lang.Integer r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r9a.c(java.lang.Integer):void");
    }

    public final void d(Integer num) {
        l9a l9aVar;
        l8a l8aVar = (l8a) this;
        if (num != null && (l9aVar = l8aVar.W.e.Y1) != null) {
            l9aVar.run();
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
        canvas.drawColor(aje.v0(null, aje.X5, false));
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
        yv7.e().k(yv7.l1, 4);
        b(true, null, null, true);
        a(true);
    }
}
