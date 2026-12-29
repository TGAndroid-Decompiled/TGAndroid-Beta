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
public abstract class mba extends Dialog {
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
    public final qba T;
    public final aba a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final gba f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final tx5 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public dz0 x;
    public boolean y;

    public mba(qba qbaVar, Context context, gba gbaVar, View view, aba abaVar, ule uleVar) {
        super(context);
        boolean z;
        au5 b;
        String str;
        ColorFilter colorFilter;
        this.T = qbaVar;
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
        this.a = abaVar;
        this.f = gbaVar;
        this.h = view;
        final gaa gaaVar = (gaa) this;
        tx5 tx5Var = new tx5((byte) 24, context, gaaVar);
        this.s = tx5Var;
        setContentView(tx5Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new vv8((byte) 6, context, gaaVar), euh.t(160, 160, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232596, 0, uleVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, euh.t(-2, -2, 17, 0, 0, 0, 0));
        r7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fj6.M0(2131745055, null), false, uleVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                gaa gaaVar2 = gaaVar;
                switch (b2) {
                    case 0:
                        gaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        gaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        gaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        gaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fj6.M0(2131745053, null), false, uleVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                gaa gaaVar2 = gaaVar;
                switch (b2) {
                    case 0:
                        gaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        gaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        gaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        gaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fj6.M0(2131745052, null), false, uleVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                gaa gaaVar2 = gaaVar;
                switch (b2) {
                    case 0:
                        gaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        gaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        gaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        gaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fj6.M0(2131745054, null), false, uleVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                gaa gaaVar2 = gaaVar;
                switch (b2) {
                    case 0:
                        gaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        gaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        gaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        gaaVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fj6.M0(2131745050, null), false, uleVar).setOnClickListener(new rz8(gaaVar, context, (byte) 9));
        tx5Var.addView(linearLayout, euh.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            tx5Var.setOnApplyWindowInsetsListener(new fu(gaaVar));
            attributes.flags |= 1024;
            z = true;
            tx5Var.setFitsSystemWindows(true);
            tx5Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        abaVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.n0(tx5Var);
        imageReceiver.k0(7);
        TLRPC.Document document = abaVar.d;
        if (document == null) {
            Drawable drawable = abaVar.H;
            if (drawable instanceof cn) {
                document = ((cn) drawable).e;
            }
        }
        if (document != null) {
            tqb d = bt3.d(document.thumbs, yle.g6, 0.2f, false);
            TLRPC.PhotoSize y = pg4.y(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = au5.b(document);
                if (d != null) {
                    d.d = 512;
                    d.e = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && dc7.W2(document, false)) {
                    d.d = 512;
                    d.e = 512;
                }
                b = au5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.W(b, str, au5.c(y, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((abaVar.H instanceof cn) && (dc7.P4(document2) || ((cn) abaVar.H).c())) {
                if (!dc7.P4(document2)) {
                    cn cnVar = (cn) abaVar.H;
                    SparseArray sparseArray = cn.r;
                    if (cnVar == null || !cnVar.k()) {
                        colorFilter = yle.m0(uleVar);
                        imageReceiver.r1 = colorFilter;
                    }
                }
                colorFilter = qbaVar.o1;
                imageReceiver.r1 = colorFilter;
            }
        }
        abaVar.getLocationOnScreen(iArr);
        rect.left = abaVar.getPaddingLeft() + iArr[0];
        rect.top = abaVar.getPaddingTop() + iArr[1];
        rect.right = (abaVar.getWidth() + iArr[0]) - abaVar.getPaddingRight();
        rect.bottom = (abaVar.getHeight() + iArr[1]) - abaVar.getPaddingBottom();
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
        ofFloat.addUpdateListener(new f8a(this, (byte) 3));
        this.R.addListener(new wl4(this, z, (byte) 28));
        ValueAnimator valueAnimator2 = this.R;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.R.setInterpolator(i63.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.R.setInterpolator(i63.g);
        }
        this.R.start();
    }

    public final void b(final boolean z, kba kbaVar, final kba kbaVar2, final boolean z2) {
        float f;
        aba abaVar = this.a;
        if (abaVar == null) {
            if (kbaVar != null) {
                kbaVar.run();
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
            abaVar.b = true;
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
                kba kbaVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                mba mbaVar = mba.this;
                mbaVar.M = floatValue;
                nm.a2(mbaVar.c, mbaVar.d, floatValue, mbaVar.e);
                mbaVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    mbaVar.w.setAlpha(mbaVar.M);
                }
                if (mbaVar.M < 0.025f && !z3) {
                    if (z2) {
                        mbaVar.a.b = false;
                        mbaVar.T.l0.invalidate();
                    }
                    ex7.e().k(ex7.m1, 4);
                }
                if (mbaVar.M < 0.5f && !z3 && (kbaVar3 = kbaVar2) != null) {
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        kbaVar3.run();
                    }
                }
            }
        });
        this.O.addListener(new lba(this, z, kbaVar2, zArr, z2, kbaVar));
        this.O.setDuration(420L);
        this.O.setInterpolator(i63.h);
        this.O.start();
    }

    public final void c(java.lang.Integer r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mba.c(java.lang.Integer):void");
    }

    public final void d(Integer num) {
        gba gbaVar;
        gaa gaaVar = (gaa) this;
        if (num != null && (gbaVar = gaaVar.W.e.Y1) != null) {
            gbaVar.run();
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
        canvas.drawColor(yle.v0(null, yle.X5, false));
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
        ex7.e().k(ex7.l1, 4);
        b(true, null, null, true);
        a(true);
    }
}
