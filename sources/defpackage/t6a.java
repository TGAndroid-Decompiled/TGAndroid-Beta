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
public abstract class t6a extends Dialog {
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
    public final x6a Q;
    public final g6a a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final m6a f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final z56 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public ky0 x;
    public boolean y;

    public t6a(x6a x6aVar, Context context, m6a m6aVar, View view, g6a g6aVar, rtb rtbVar) {
        super(context);
        boolean z;
        cr5 b;
        String str;
        ColorFilter colorFilter;
        this.Q = x6aVar;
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
        this.a = g6aVar;
        this.f = m6aVar;
        this.h = view;
        final m5a m5aVar = (m5a) this;
        z56 z56Var = new z56((byte) 21, context, m5aVar);
        this.s = z56Var;
        setContentView(z56Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new xv8((byte) 4, context, m5aVar), sye.t(160, 160, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232585, 0, rtbVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, sye.t(-2, -2, 17, 0, 0, 0, 0));
        r7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, of6.M0(2131745247, null), false, rtbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                m5a m5aVar2 = m5aVar;
                switch (b2) {
                    case 0:
                        m5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        m5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        m5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        m5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, of6.M0(2131745245, null), false, rtbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                m5a m5aVar2 = m5aVar;
                switch (b2) {
                    case 0:
                        m5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        m5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        m5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        m5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, of6.M0(2131745244, null), false, rtbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                m5a m5aVar2 = m5aVar;
                switch (b2) {
                    case 0:
                        m5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        m5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        m5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        m5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, of6.M0(2131745246, null), false, rtbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                m5a m5aVar2 = m5aVar;
                switch (b2) {
                    case 0:
                        m5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        m5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        m5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        m5aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, of6.M0(2131745242, null), false, rtbVar).setOnClickListener(new v29(m5aVar, context, (byte) 7));
        z56Var.addView(linearLayout, sye.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            z56Var.setOnApplyWindowInsetsListener(new ft(m5aVar));
            attributes.flags |= 1024;
            z = true;
            z56Var.setFitsSystemWindows(true);
            z56Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        g6aVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.p0(z56Var);
        imageReceiver.m0(7);
        TLRPC.Document document = g6aVar.d;
        if (document == null) {
            Drawable drawable = g6aVar.F;
            if (drawable instanceof dm) {
                document = ((dm) drawable).e;
            }
        }
        if (document != null) {
            bmb d = mr3.d(document.thumbs, wtb.m6, 0.2f, false);
            TLRPC.PhotoSize x = pe4.x(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = cr5.b(document);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && s87.K2(document, false)) {
                    d.e = 512;
                    d.f = 512;
                }
                b = cr5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.Y(b, str, cr5.c(x, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((g6aVar.F instanceof dm) && (s87.B4(document2) || ((dm) g6aVar.F).c())) {
                if (!s87.B4(document2)) {
                    dm dmVar = (dm) g6aVar.F;
                    SparseArray sparseArray = dm.r;
                    if (dmVar == null || !dmVar.k()) {
                        colorFilter = wtb.n0(rtbVar);
                        imageReceiver.p1 = colorFilter;
                    }
                }
                colorFilter = x6aVar.l1;
                imageReceiver.p1 = colorFilter;
            }
        }
        g6aVar.getLocationOnScreen(iArr);
        rect.left = g6aVar.getPaddingLeft() + iArr[0];
        rect.top = g6aVar.getPaddingTop() + iArr[1];
        rect.right = (g6aVar.getWidth() + iArr[0]) - g6aVar.getPaddingRight();
        rect.bottom = (g6aVar.getHeight() + iArr[1]) - g6aVar.getPaddingBottom();
        ol.X1(rect, rect2, this.J, rect3);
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
        ofFloat.addUpdateListener(new o89(this, (byte) 23));
        this.O.addListener(new s6a((byte) 0, this, z));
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

    public final void b(final boolean z, q6a q6aVar, final q6a q6aVar2, final boolean z2) {
        float f;
        g6a g6aVar = this.a;
        if (g6aVar == null) {
            if (q6aVar != null) {
                q6aVar.run();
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
            g6aVar.b = true;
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
                q6a q6aVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                t6a t6aVar = t6a.this;
                t6aVar.J = floatValue;
                ol.X1(t6aVar.c, t6aVar.d, floatValue, t6aVar.e);
                t6aVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    t6aVar.w.setAlpha(t6aVar.J);
                }
                if (t6aVar.J < 0.025f && !z3) {
                    if (z2) {
                        t6aVar.a.b = false;
                        t6aVar.Q.i0.invalidate();
                    }
                    ds7.e().k(ds7.k1, 4);
                }
                if (t6aVar.J < 0.5f && !z3 && (q6aVar3 = q6aVar2) != null) {
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        q6aVar3.run();
                    }
                }
            }
        });
        this.L.addListener(new r6a(this, z, q6aVar2, zArr, z2, q6aVar));
        this.L.setDuration(420L);
        this.L.setInterpolator(j63.h);
        this.L.start();
    }

    public final void c(java.lang.Integer r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t6a.c(java.lang.Integer):void");
    }

    public final void d(Integer num) {
        m6a m6aVar;
        m5a m5aVar = (m5a) this;
        if (num != null && (m6aVar = m5aVar.T.e.V1) != null) {
            m6aVar.run();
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
        ds7.e().k(ds7.j1, 4);
        b(true, null, null, true);
        a(true);
    }
}
