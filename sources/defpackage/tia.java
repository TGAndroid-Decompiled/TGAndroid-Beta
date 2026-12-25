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
public abstract class tia extends Dialog {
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
    public final xia T;
    public final gia a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final nia f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final ff6 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public h01 x;
    public boolean y;

    public tia(xia xiaVar, Context context, nia niaVar, View view, gia giaVar, z6c z6cVar) {
        super(context);
        boolean z;
        tz5 b;
        String str;
        ColorFilter colorFilter;
        this.T = xiaVar;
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
        this.a = giaVar;
        this.f = niaVar;
        this.h = view;
        final mha mhaVar = (mha) this;
        ff6 ff6Var = new ff6((byte) 21, context, mhaVar);
        this.s = ff6Var;
        setContentView(ff6Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new a79((byte) 5, context, mhaVar), eff.t(160, 160, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232596, 0, z6cVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, eff.t(-2, -2, 17, 0, 0, 0, 0));
        t7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, uo6.M0(2131745088, null), false, z6cVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                mha mhaVar2 = mhaVar;
                switch (b2) {
                    case 0:
                        mhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        mhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        mhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        mhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, uo6.M0(2131745086, null), false, z6cVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                mha mhaVar2 = mhaVar;
                switch (b2) {
                    case 0:
                        mhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        mhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        mhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        mhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, uo6.M0(2131745085, null), false, z6cVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                mha mhaVar2 = mhaVar;
                switch (b2) {
                    case 0:
                        mhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        mhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        mhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        mhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, uo6.M0(2131745087, null), false, z6cVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                mha mhaVar2 = mhaVar;
                switch (b2) {
                    case 0:
                        mhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        mhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        mhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        mhaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, uo6.M0(2131745083, null), false, z6cVar).setOnClickListener(new t59(mhaVar, context, (byte) 9));
        ff6Var.addView(linearLayout, eff.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            ff6Var.setOnApplyWindowInsetsListener(new vu(mhaVar));
            attributes.flags |= 1024;
            z = true;
            ff6Var.setFitsSystemWindows(true);
            ff6Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        giaVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.o0(ff6Var);
        imageReceiver.l0(7);
        TLRPC.Document document = giaVar.d;
        if (document == null) {
            Drawable drawable = giaVar.H;
            if (drawable instanceof rn) {
                document = ((rn) drawable).e;
            }
        }
        if (document != null) {
            jzb d = fw3.d(document.thumbs, d7c.g6, 0.2f, false);
            TLRPC.PhotoSize y = mk4.y(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = tz5.b(document);
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && qh7.U2(document, false)) {
                    d.d = 512;
                    d.e = 512;
                }
                b = tz5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.X(b, str, tz5.c(y, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((giaVar.H instanceof rn) && (qh7.N4(document2) || ((rn) giaVar.H).c())) {
                if (!qh7.N4(document2)) {
                    rn rnVar = (rn) giaVar.H;
                    SparseArray sparseArray = rn.r;
                    if (rnVar == null || !rnVar.k()) {
                        colorFilter = d7c.m0(z6cVar);
                        imageReceiver.r1 = colorFilter;
                    }
                }
                colorFilter = xiaVar.o1;
                imageReceiver.r1 = colorFilter;
            }
        }
        giaVar.getLocationOnScreen(iArr);
        rect.left = giaVar.getPaddingLeft() + iArr[0];
        rect.top = giaVar.getPaddingTop() + iArr[1];
        rect.right = (giaVar.getWidth() + iArr[0]) - giaVar.getPaddingRight();
        rect.bottom = (giaVar.getHeight() + iArr[1]) - giaVar.getPaddingBottom();
        cn.a2(rect, rect2, this.M, rect3);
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
        ofFloat.addUpdateListener(new nfa(this, (byte) 3));
        this.R.addListener(new wp4((byte) 29, this, z));
        ValueAnimator valueAnimator2 = this.R;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.R.setInterpolator(k93.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.R.setInterpolator(k93.g);
        }
        this.R.start();
    }

    public final void b(final boolean z, ria riaVar, final ria riaVar2, final boolean z2) {
        float f;
        gia giaVar = this.a;
        if (giaVar == null) {
            if (riaVar != null) {
                riaVar.run();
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
            giaVar.b = true;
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
                ria riaVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                tia tiaVar = tia.this;
                tiaVar.M = floatValue;
                cn.a2(tiaVar.c, tiaVar.d, floatValue, tiaVar.e);
                tiaVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    tiaVar.w.setAlpha(tiaVar.M);
                }
                if (tiaVar.M < 0.025f && !z3) {
                    if (z2) {
                        tiaVar.a.b = false;
                        tiaVar.T.l0.invalidate();
                    }
                    v28.e().k(v28.m1, 4);
                }
                if (tiaVar.M < 0.5f && !z3 && (riaVar3 = riaVar2) != null) {
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        riaVar3.run();
                    }
                }
            }
        });
        this.O.addListener(new sia(this, z, riaVar2, zArr, z2, riaVar));
        this.O.setDuration(420L);
        this.O.setInterpolator(k93.h);
        this.O.start();
    }

    public final void c(java.lang.Integer r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tia.c(java.lang.Integer):void");
    }

    public final void d(Integer num) {
        nia niaVar;
        mha mhaVar = (mha) this;
        if (num != null && (niaVar = mhaVar.W.e.Y1) != null) {
            niaVar.run();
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
        canvas.drawColor(d7c.v0(null, d7c.X5, false));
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
        v28.e().k(v28.l1, 4);
        b(true, null, null, true);
        a(true);
    }
}
