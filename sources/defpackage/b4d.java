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
public final class b4d extends FrameLayout {
    public final yxb a;
    public final FrameLayout b;
    public final ad0 c;
    public final mf0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final a4d h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public b4d(yxb yxbVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new ad0((yxb) null);
        this.a = yxbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, h3f.c(-1.0f, -1));
        int i = cyb.U6;
        int u0 = cyb.u0(i, yxbVar);
        int u02 = cyb.u0(i, yxbVar);
        int i2 = cyb.c6;
        wv9 W = cyb.W(u0, cyb.s(u02, cyb.u0(i2, yxbVar)), bm.M(32.0f), bm.M(32.0f));
        azb M = ezb.M(i);
        azb p = ezb.p(i, i2);
        frameLayout.setBackground(W);
        ezb.j(frameLayout, W, M, p, yxbVar);
        r9f.b(this, 0.02f, 1.2f);
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.setRoundRadius(bm.M(18.0f));
        frameLayout.addView(mf0Var, h3f.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        ezb.X(textView, cyb.A6, yxbVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        frameLayout.addView(textView, h3f.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        a4d a4dVar = new a4d(this, context);
        this.h = a4dVar;
        frameLayout.addView(a4dVar, h3f.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232038);
        ezb.s(imageView, cyb.x6, yxbVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, h3f.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new wg(this, yxbVar, runnable, runnable2, (byte) 21));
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
        a4d a4dVar = this.h;
        mf0 mf0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            ad0 ad0Var = this.c;
            ad0Var.q(user4);
            mf0Var.g(this.r, ad0Var);
            textView.setText(rlc.r(this.r));
            if (!TextUtils.isEmpty(str)) {
                a4dVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
            a4dVar.c(null, z);
            imageView.setVisibility(8);
        } else if (!TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(0);
            if (this.e == null) {
                ShapeDrawable H = cyb.H(bm.M(34.0f), -1);
                this.e = H;
                ezb.x(mf0Var, H, cyb.xi, this.a, PorterDuff.Mode.SRC_IN);
            }
            mf0Var.setImageDrawable(new lp2(this.e, getContext().getResources().getDrawable(2131231837).mutate()));
            textView.setText(hi6.M0(2131742651, null));
            a4dVar.c(str, z);
            imageView.setVisibility(8);
        } else {
            setClickable(false);
            setVisibility(8);
            a4dVar.c(null, true);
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
        a4d a4dVar = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a4dVar.getLayoutParams();
        int ceil = ((int) Math.ceil(a4dVar.a())) + 1 + layoutParams.leftMargin + layoutParams.rightMargin;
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
