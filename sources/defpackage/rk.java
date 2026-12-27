package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class rk extends os9 {
    public final hi m1;

    public rk(Context context, int i, ua3 ua3Var, hi hiVar) {
        super(1, ua3Var, context, true);
        int i2;
        this.m1 = hiVar;
        this.x0 = false;
        this.w0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.Q = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, tzg.x(-1, -2, 51));
        ?? imageView = new ImageView(context);
        imageView.f(2131624198, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, tzg.d(160, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        g19.w(textView, 1, 24.0f);
        qsd.X(textView, ord.d5, ua3Var);
        if (i == 0) {
            textView.setText(qo6.M0(2131745753, null));
        } else if (i == 6) {
            textView.setText(qo6.M0(2131745755, null));
        } else if (i == 1) {
            textView.setText(qo6.M0(2131745752, null));
        } else if (i == 2) {
            textView.setText(qo6.M0(2131745756, null));
        } else if (i == 5) {
            textView.setText(qo6.M0(2131745754, null));
        } else if (i == 100) {
            textView.setText(qo6.M0(2131745792, null));
        }
        TextView m = g19.m(frameLayout, textView, tzg.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        m.setTextSize(1, 14.0f);
        qsd.X(m, ord.l5, ua3Var);
        de9.p(m, 1, null, 2131745779);
        frameLayout.addView(m, tzg.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        qsd.D(editTextBoldCursor, ord.B6, ua3Var);
        int i3 = ord.A6;
        qsd.X(editTextBoldCursor, i3, ua3Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        qsd.F(editTextBoldCursor, ord.e6, ord.f6, ord.j7, ua3Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(qo6.M0(2131745780, null));
        qsd.l(editTextBoldCursor, 30, i3, ua3Var);
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 22));
        frameLayout.addView(editTextBoldCursor, tzg.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        view.setBackground(grd.f(ord.xi, 8.0f));
        frameLayout2.addView(view, tzg.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout2.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        qsd.X(textView2, ord.Bi, ua3Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        frameLayout2.addView(textView2, tzg.e(-2, -2, 17));
        this.k1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(qo6.M0(2131745770, null));
        m6h.a(frameLayout2);
        view.setOnClickListener(new v0(this, i, (byte) 23));
        frameLayout.addView((View) frameLayout2, tzg.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.R0 = true;
    }
}
