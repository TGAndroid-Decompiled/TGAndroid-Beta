package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class sk extends ur9 {
    public final ii m1;

    public sk(Context context, int i, ab3 ab3Var, ii iiVar) {
        super(1, ab3Var, context, true);
        int i2;
        this.m1 = iiVar;
        this.x0 = false;
        this.w0 = false;
        ScrollView scrollView = new ScrollView(context);
        scrollView.setFillViewport(true);
        this.Q = scrollView;
        FrameLayout frameLayout = new FrameLayout(context);
        scrollView.addView(frameLayout, eff.x(-1, -2, 51));
        ?? imageView = new ImageView(context);
        imageView.f(2131624198, 120, 120, null);
        imageView.d();
        frameLayout.addView((View) imageView, eff.d(160, 160.0f, 49, 17.0f, 14.0f, 17.0f, 0.0f));
        TextView textView = new TextView(context);
        k09.w(textView, 1, 24.0f);
        f8c.X(textView, d7c.d5, ab3Var);
        if (i == 0) {
            textView.setText(uo6.M0(2131745753, null));
        } else if (i == 6) {
            textView.setText(uo6.M0(2131745755, null));
        } else if (i == 1) {
            textView.setText(uo6.M0(2131745752, null));
        } else if (i == 2) {
            textView.setText(uo6.M0(2131745756, null));
        } else if (i == 5) {
            textView.setText(uo6.M0(2131745754, null));
        } else if (i == 100) {
            textView.setText(uo6.M0(2131745792, null));
        }
        TextView m = k09.m(frameLayout, textView, eff.d(-2, -2.0f, 49, 17.0f, 197.0f, 17.0f, 0.0f), context);
        m.setTextSize(1, 14.0f);
        f8c.X(m, d7c.l5, ab3Var);
        hd9.p(m, 1, null, 2131745779);
        frameLayout.addView(m, eff.d(-2, -2.0f, 49, 30.0f, 235.0f, 30.0f, 44.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.l1 = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        f8c.D(editTextBoldCursor, d7c.B6, ab3Var);
        int i3 = d7c.A6;
        f8c.X(editTextBoldCursor, i3, ab3Var);
        editTextBoldCursor.setBackgroundDrawable(null);
        f8c.F(editTextBoldCursor, d7c.e6, d7c.f6, d7c.j7, ab3Var);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        editTextBoldCursor.setGravity(i2);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(uo6.M0(2131745780, null));
        f8c.l(editTextBoldCursor, 30, i3, ab3Var);
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 22));
        frameLayout.addView(editTextBoldCursor, eff.d(-1, 36.0f, 51, 17.0f, 305.0f, 17.0f, 0.0f));
        ?? frameLayout2 = new FrameLayout(context);
        View view = new View(context);
        frameLayout2.a = view;
        view.setBackground(v6c.f(d7c.xi, 8.0f));
        frameLayout2.addView(view, eff.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        frameLayout2.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        f8c.X(textView2, d7c.Bi, ab3Var);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        frameLayout2.addView(textView2, eff.e(-2, -2, 17));
        this.k1 = frameLayout2;
        frameLayout2.setBackground(null);
        frameLayout2.setText(uo6.M0(2131745770, null));
        slf.a(frameLayout2);
        view.setOnClickListener(new v0(this, i, (byte) 23));
        frameLayout.addView((View) frameLayout2, eff.d(-1, 50.0f, 51, 0.0f, 357.0f, 0.0f, 0.0f));
        this.R0 = true;
    }
}
