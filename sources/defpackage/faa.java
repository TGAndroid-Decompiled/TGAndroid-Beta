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
public abstract class faa extends Dialog {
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
    public final jaa Q;
    public final r9a a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final x9a f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final q86 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public vy0 x;
    public boolean y;

    public faa(jaa jaaVar, Context context, x9a x9aVar, View view, r9a r9aVar, rxb rxbVar) {
        super(context);
        boolean z;
        qt5 b;
        String str;
        ColorFilter colorFilter;
        this.Q = jaaVar;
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
        this.a = r9aVar;
        this.f = x9aVar;
        this.h = view;
        final x8a x8aVar = (x8a) this;
        q86 q86Var = new q86((byte) 21, context, x8aVar);
        this.s = q86Var;
        setContentView(q86Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new lz8((byte) 5, context, x8aVar), x2f.t(160, 160, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232591, 0, rxbVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, x2f.t(-2, -2, 17, 0, 0, 0, 0));
        t7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fi6.M0(2131745166, null), false, rxbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                x8a x8aVar2 = x8aVar;
                switch (b2) {
                    case 0:
                        x8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        x8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        x8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        x8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fi6.M0(2131745164, null), false, rxbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                x8a x8aVar2 = x8aVar;
                switch (b2) {
                    case 0:
                        x8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        x8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        x8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        x8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fi6.M0(2131745163, null), false, rxbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                x8a x8aVar2 = x8aVar;
                switch (b2) {
                    case 0:
                        x8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        x8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        x8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        x8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fi6.M0(2131745165, null), false, rxbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                x8a x8aVar2 = x8aVar;
                switch (b2) {
                    case 0:
                        x8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        x8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        x8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        x8aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        t7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fi6.M0(2131745161, null), false, rxbVar).setOnClickListener(new gy8(x8aVar, context, (byte) 9));
        q86Var.addView(linearLayout, x2f.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            q86Var.setOnApplyWindowInsetsListener(new tt(x8aVar));
            attributes.flags |= 1024;
            z = true;
            q86Var.setFitsSystemWindows(true);
            q86Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        r9aVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.p0(q86Var);
        imageReceiver.m0(7);
        TLRPC.Document document = r9aVar.d;
        if (document == null) {
            Drawable drawable = r9aVar.F;
            if (drawable instanceof qm) {
                document = ((qm) drawable).e;
            }
        }
        if (document != null) {
            aqb d = is3.d(document.thumbs, vxb.g6, 0.2f, false);
            TLRPC.PhotoSize x = uf4.x(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = qt5.b(document);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && xa7.M2(document, false)) {
                    d.e = 512;
                    d.f = 512;
                }
                b = qt5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.Y(b, str, qt5.c(x, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((r9aVar.F instanceof qm) && (xa7.D4(document2) || ((qm) r9aVar.F).c())) {
                if (!xa7.D4(document2)) {
                    qm qmVar = (qm) r9aVar.F;
                    SparseArray sparseArray = qm.r;
                    if (qmVar == null || !qmVar.k()) {
                        colorFilter = vxb.l0(rxbVar);
                        imageReceiver.p1 = colorFilter;
                    }
                }
                colorFilter = jaaVar.l1;
                imageReceiver.p1 = colorFilter;
            }
        }
        r9aVar.getLocationOnScreen(iArr);
        rect.left = r9aVar.getPaddingLeft() + iArr[0];
        rect.top = r9aVar.getPaddingTop() + iArr[1];
        rect.right = (r9aVar.getWidth() + iArr[0]) - r9aVar.getPaddingRight();
        rect.bottom = (r9aVar.getHeight() + iArr[1]) - r9aVar.getPaddingBottom();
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
        ofFloat.addUpdateListener(new aaa(this, (byte) 0));
        this.O.addListener(new eaa((byte) 0, this, z));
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

    public final void b(final boolean z, caa caaVar, final caa caaVar2, final boolean z2) {
        float f;
        r9a r9aVar = this.a;
        if (r9aVar == null) {
            if (caaVar != null) {
                caaVar.run();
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
            r9aVar.b = true;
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
                caa caaVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                faa faaVar = faa.this;
                faaVar.J = floatValue;
                bm.Z1(faaVar.c, faaVar.d, floatValue, faaVar.e);
                faaVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    faaVar.w.setAlpha(faaVar.J);
                }
                if (faaVar.J < 0.025f && !z3) {
                    if (z2) {
                        faaVar.a.b = false;
                        faaVar.Q.i0.invalidate();
                    }
                    ov7.e().k(ov7.m1, 4);
                }
                if (faaVar.J < 0.5f && !z3 && (caaVar3 = caaVar2) != null) {
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        caaVar3.run();
                    }
                }
            }
        });
        this.L.addListener(new daa(this, z, caaVar2, zArr, z2, caaVar));
        this.L.setDuration(420L);
        this.L.setInterpolator(f73.h);
        this.L.start();
    }

    public final void c(java.lang.Integer r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.faa.c(java.lang.Integer):void");
    }

    public final void d(Integer num) {
        x9a x9aVar;
        x8a x8aVar = (x8a) this;
        if (num != null && (x9aVar = x8aVar.T.e.V1) != null) {
            x9aVar.run();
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
        canvas.drawColor(vxb.v0(null, vxb.X5, false));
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
        ov7.e().k(ov7.l1, 4);
        b(true, null, null, true);
        a(true);
    }
}
