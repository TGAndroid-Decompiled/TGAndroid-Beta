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
public final class d4d extends FrameLayout {
    public final ayb a;
    public final FrameLayout b;
    public final ad0 c;
    public final mf0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final c4d h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public d4d(ayb aybVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new ad0((ayb) null);
        this.a = aybVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, j3f.c(-1.0f, -1));
        int i = eyb.U6;
        int u0 = eyb.u0(i, aybVar);
        int u02 = eyb.u0(i, aybVar);
        int i2 = eyb.c6;
        xv9 W = eyb.W(u0, eyb.s(u02, eyb.u0(i2, aybVar)), bm.M(32.0f), bm.M(32.0f));
        czb M = gzb.M(i);
        czb p = gzb.p(i, i2);
        frameLayout.setBackground(W);
        gzb.j(frameLayout, W, M, p, aybVar);
        t9f.b(this, 0.02f, 1.2f);
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        mf0Var.setRoundRadius(bm.M(18.0f));
        frameLayout.addView(mf0Var, j3f.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        gzb.X(textView, eyb.A6, aybVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        frameLayout.addView(textView, j3f.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        c4d c4dVar = new c4d(this, context);
        this.h = c4dVar;
        frameLayout.addView(c4dVar, j3f.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232038);
        gzb.s(imageView, eyb.x6, aybVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, j3f.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new wg(this, aybVar, runnable, runnable2, (byte) 21));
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
        c4d c4dVar = this.h;
        mf0 mf0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            ad0 ad0Var = this.c;
            ad0Var.q(user4);
            mf0Var.g(this.r, ad0Var);
            textView.setText(tlc.r(this.r));
            if (!TextUtils.isEmpty(str)) {
                c4dVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
            c4dVar.c(null, z);
            imageView.setVisibility(8);
        } else if (!TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(0);
            if (this.e == null) {
                ShapeDrawable H = eyb.H(bm.M(34.0f), -1);
                this.e = H;
                gzb.x(mf0Var, H, eyb.xi, this.a, PorterDuff.Mode.SRC_IN);
            }
            mf0Var.setImageDrawable(new lp2(this.e, getContext().getResources().getDrawable(2131231837).mutate()));
            textView.setText(ii6.M0(2131742651, null));
            c4dVar.c(str, z);
            imageView.setVisibility(8);
        } else {
            setClickable(false);
            setVisibility(8);
            c4dVar.c(null, true);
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
        c4d c4dVar = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c4dVar.getLayoutParams();
        int ceil = ((int) Math.ceil(c4dVar.a())) + 1 + layoutParams.leftMargin + layoutParams.rightMargin;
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
