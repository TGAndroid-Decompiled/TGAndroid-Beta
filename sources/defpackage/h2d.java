package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class h2d extends FrameLayout {
    public final iwb a;
    public final FrameLayout b;
    public final zc0 c;
    public final lf0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final g2d h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public h2d(iwb iwbVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new zc0((iwb) null);
        this.a = iwbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, k1f.c(-1.0f, -1));
        int i = nwb.a7;
        int w0 = nwb.w0(i, iwbVar);
        int w02 = nwb.w0(i, iwbVar);
        int i2 = nwb.i6;
        pg0 Z = nwb.Z(w0, nwb.v(w02, nwb.w0(i2, iwbVar)), bm.M(32.0f), bm.M(32.0f));
        hxb M = lxb.M(i);
        hxb p = lxb.p(i, i2);
        frameLayout.setBackground(Z);
        lxb.j(frameLayout, Z, M, p, iwbVar);
        w7f.b(this, 0.02f, 1.2f);
        lf0 lf0Var = new lf0(context);
        this.d = lf0Var;
        lf0Var.setRoundRadius(bm.M(18.0f));
        frameLayout.addView(lf0Var, k1f.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        lxb.X(textView, nwb.G6, iwbVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        frameLayout.addView(textView, k1f.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        g2d g2dVar = new g2d(this, context);
        this.h = g2dVar;
        frameLayout.addView(g2dVar, k1f.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232038);
        lxb.s(imageView, nwb.D6, iwbVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, k1f.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new wg(this, iwbVar, runnable, runnable2, (byte) 21));
    }

    public final void a(String str, TLRPC.User user) {
        long j;
        boolean z;
        TLRPC.User user2 = this.r;
        long j2 = 0;
        if (user2 == null) {
            j = 0;
        } else {
            j = user2.id;
        }
        if (user != null) {
            j2 = user.id;
        }
        if (j != j2) {
            z = true;
        } else {
            z = false;
        }
        this.r = user;
        this.s = str;
        setClickable(!TextUtils.isEmpty(str));
        TLRPC.User user3 = this.r;
        TextView textView = this.f;
        ImageView imageView = this.n;
        g2d g2dVar = this.h;
        lf0 lf0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            zc0 zc0Var = this.c;
            zc0Var.q(user4);
            lf0Var.g(this.r, zc0Var);
            textView.setText(bkc.r(this.r));
            if (!TextUtils.isEmpty(str)) {
                g2dVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
            g2dVar.c(null, z);
            imageView.setVisibility(8);
        } else if (!TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(0);
            if (this.e == null) {
                ShapeDrawable K = nwb.K(bm.M(34.0f), -1);
                this.e = K;
                lxb.x(lf0Var, K, nwb.Di, this.a, PorterDuff.Mode.SRC_IN);
            }
            lf0Var.setImageDrawable(new zo2(this.e, getContext().getResources().getDrawable(2131231837).mutate()));
            textView.setText(kh6.M0(2131742682, null));
            g2dVar.c(str, z);
            imageView.setVisibility(8);
        } else {
            setClickable(false);
            setVisibility(8);
            g2dVar.c(null, true);
        }
    }

    public float getContentBottom() {
        FrameLayout frameLayout = this.b;
        return (frameLayout.getScaleY() * (frameLayout.getHeight() - frameLayout.getPivotY())) + frameLayout.getPivotY() + frameLayout.getY();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout = this.b;
        int round = Math.round((getMeasuredHeight() - (frameLayout.getScaleY() * frameLayout.getMeasuredHeight())) / 2.0f);
        frameLayout.layout(0, round, frameLayout.getMeasuredWidth(), frameLayout.getMeasuredHeight() + round);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        g2d g2dVar = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) g2dVar.getLayoutParams();
        int ceil = ((int) Math.ceil(g2dVar.a())) + 1 + layoutParams.leftMargin + layoutParams.rightMargin;
        setMeasuredDimension(View.resolveSize(Math.max(getMeasuredWidth(), ceil), i), getMeasuredHeight());
        int max = Math.max(getMeasuredWidth(), ceil);
        float measuredWidth = getMeasuredWidth() / max;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        FrameLayout frameLayout = this.b;
        frameLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        frameLayout.setScaleX(measuredWidth);
        frameLayout.setScaleY(measuredWidth);
    }
}
