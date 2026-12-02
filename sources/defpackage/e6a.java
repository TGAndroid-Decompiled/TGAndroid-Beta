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
public abstract class e6a extends Dialog {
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
    public final i6a Q;
    public final r5a a;
    public final ImageReceiver b;
    public final Rect c;
    public final Rect d;
    public final Rect e;
    public final x5a f;
    public final View h;
    public Bitmap n;
    public Paint r;
    public final f56 s;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout w;
    public yx0 x;
    public boolean y;

    public e6a(i6a i6aVar, Context context, x5a x5aVar, View view, r5a r5aVar, atb atbVar) {
        super(context);
        boolean z;
        iq5 b;
        String str;
        ColorFilter colorFilter;
        this.Q = i6aVar;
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
        this.a = r5aVar;
        this.f = x5aVar;
        this.h = view;
        final x4a x4aVar = (x4a) this;
        f56 f56Var = new f56((byte) 21, context, x4aVar);
        this.s = f56Var;
        setContentView(f56Var, new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(new iv8((byte) 4, context, x4aVar), vxe.t(160, 160, 17, 0, 0, 0, 16));
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232585, 0, atbVar, context);
        this.w = actionBarPopupWindow$ActionBarPopupWindowLayout;
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, vxe.t(-2, -2, 17, 0, 0, 0, 0));
        r7.c(true, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ue6.M0(2131745247, null), false, atbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                x4a x4aVar2 = x4aVar;
                switch (b2) {
                    case 0:
                        x4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        x4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        x4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        x4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ue6.M0(2131745245, null), false, atbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                x4a x4aVar2 = x4aVar;
                switch (b2) {
                    case 0:
                        x4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        x4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        x4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        x4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ue6.M0(2131745244, null), false, atbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                x4a x4aVar2 = x4aVar;
                switch (b2) {
                    case 0:
                        x4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        x4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        x4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        x4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ue6.M0(2131745246, null), false, atbVar).setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view2) {
                byte b2 = r2;
                x4a x4aVar2 = x4aVar;
                switch (b2) {
                    case 0:
                        x4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 3600)));
                        return;
                    case 1:
                        x4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 7200)));
                        return;
                    case 2:
                        x4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 28800)));
                        return;
                    default:
                        x4aVar2.c(Integer.valueOf((int) ((System.currentTimeMillis() / 1000) + 172800)));
                        return;
                }
            }
        });
        r7.c(false, true, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, ue6.M0(2131745242, null), false, atbVar).setOnClickListener(new f29(x4aVar, context, (byte) 7));
        f56Var.addView(linearLayout, vxe.e(-2, -2, 17));
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(2131755178);
            window.setBackgroundDrawable(null);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.gravity = 51;
            attributes.dimAmount = 0.0f;
            attributes.flags = (attributes.flags & (-3)) | (-2147286784);
            f56Var.setOnApplyWindowInsetsListener(new ss(x4aVar));
            attributes.flags |= 1024;
            z = true;
            f56Var.setFitsSystemWindows(true);
            f56Var.setSystemUiVisibility(1284);
            attributes.height = -1;
            if (Build.VERSION.SDK_INT >= 28) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            window.setAttributes(attributes);
        } else {
            z = true;
        }
        r5aVar.b = z;
        f();
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        imageReceiver.p0(f56Var);
        imageReceiver.m0(7);
        TLRPC.Document document = r5aVar.d;
        if (document == null) {
            Drawable drawable = r5aVar.F;
            if (drawable instanceof vl) {
                document = ((vl) drawable).e;
            }
        }
        if (document != null) {
            jlb d = rq3.d(document.thumbs, etb.m6, 0.2f, false);
            TLRPC.PhotoSize x = ud4.x(document.thumbs, 90, false, null, false);
            if ("video/webm".equals(document.mime_type)) {
                b = iq5.b(document);
                if (d != null) {
                    d.e = 512;
                    d.f = 512;
                }
                str = "160_160_g";
            } else {
                if (d != null && z77.K2(document, false)) {
                    d.e = 512;
                    d.f = 512;
                }
                b = iq5.b(document);
                str = "160_160";
            }
            TLRPC.Document document2 = document;
            imageReceiver.Y(b, str, iq5.c(x, document), "160_160", null, null, d, document.size, null, document2, 1);
            if ((r5aVar.F instanceof vl) && (z77.B4(document2) || ((vl) r5aVar.F).c())) {
                if (!z77.B4(document2)) {
                    vl vlVar = (vl) r5aVar.F;
                    SparseArray sparseArray = vl.r;
                    if (vlVar == null || !vlVar.k()) {
                        colorFilter = etb.n0(atbVar);
                        imageReceiver.p1 = colorFilter;
                    }
                }
                colorFilter = i6aVar.l1;
                imageReceiver.p1 = colorFilter;
            }
        }
        r5aVar.getLocationOnScreen(iArr);
        rect.left = r5aVar.getPaddingLeft() + iArr[0];
        rect.top = r5aVar.getPaddingTop() + iArr[1];
        rect.right = (r5aVar.getWidth() + iArr[0]) - r5aVar.getPaddingRight();
        rect.bottom = (r5aVar.getHeight() + iArr[1]) - r5aVar.getPaddingBottom();
        gl.X1(rect, rect2, this.J, rect3);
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
        ofFloat.addUpdateListener(new x79(this, (byte) 23));
        this.O.addListener(new d6a((byte) 0, this, z));
        ValueAnimator valueAnimator2 = this.O;
        if (z) {
            valueAnimator2.setDuration(360L);
            this.O.setInterpolator(q53.h);
        } else {
            valueAnimator2.setDuration(240L);
            this.O.setInterpolator(q53.g);
        }
        this.O.start();
    }

    public final void b(final boolean z, b6a b6aVar, final b6a b6aVar2, final boolean z2) {
        float f;
        r5a r5aVar = this.a;
        if (r5aVar == null) {
            if (b6aVar != null) {
                b6aVar.run();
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
            r5aVar.b = true;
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
                b6a b6aVar3;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                e6a e6aVar = e6a.this;
                e6aVar.J = floatValue;
                gl.X1(e6aVar.c, e6aVar.d, floatValue, e6aVar.e);
                e6aVar.s.invalidate();
                boolean z3 = z;
                if (!z3) {
                    e6aVar.w.setAlpha(e6aVar.J);
                }
                if (e6aVar.J < 0.025f && !z3) {
                    if (z2) {
                        e6aVar.a.b = false;
                        e6aVar.Q.i0.invalidate();
                    }
                    or7.e().k(or7.k1, 4);
                }
                if (e6aVar.J < 0.5f && !z3 && (b6aVar3 = b6aVar2) != null) {
                    boolean[] zArr2 = zArr;
                    if (!zArr2[0]) {
                        zArr2[0] = true;
                        b6aVar3.run();
                    }
                }
            }
        });
        this.L.addListener(new c6a(this, z, b6aVar2, zArr, z2, b6aVar));
        this.L.setDuration(420L);
        this.L.setInterpolator(q53.h);
        this.L.start();
    }

    public final void c(java.lang.Integer r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e6a.c(java.lang.Integer):void");
    }

    public final void d(Integer num) {
        x5a x5aVar;
        x4a x4aVar = (x4a) this;
        if (num != null && (x5aVar = x4aVar.T.e.V1) != null) {
            x5aVar.run();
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
        canvas.drawColor(etb.w0(null, etb.d6, false));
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
        or7.e().k(or7.j1, 4);
        b(true, null, null, true);
        a(true);
    }
}
