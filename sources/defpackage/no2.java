package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class no2 extends LinearLayout {
    public final lo2 a;
    public final lo2 b;
    public final lo2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final oo2 f;

    public no2(oo2 oo2Var, Context context) {
        super(context);
        this.f = oo2Var;
        setOrientation(1);
        setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
        lo2 lo2Var = new lo2(oo2Var, context);
        this.a = lo2Var;
        lo2Var.a(0);
        addView(lo2Var, n0f.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        lo2 lo2Var2 = new lo2(oo2Var, context);
        this.b = lo2Var2;
        lo2Var2.a(1);
        addView(lo2Var2, n0f.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        lo2 lo2Var3 = new lo2(oo2Var, context);
        this.c = lo2Var3;
        lo2Var3.a(2);
        addView(lo2Var3, n0f.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, n0f.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(fg6.M0(2131747340, null).toUpperCase());
        textView.setTypeface(ul.o());
        linearLayout.addView(textView, n0f.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(svb.b0(ul.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(fg6.M0(2131751312, null), 6);
        editTextBoldCursor.setTypeface(ul.o());
        editTextBoldCursor.addTextChangedListener(new mo2(this));
        editTextBoldCursor.setOnFocusChangeListener(new xt0(this, (byte) 3));
        editTextBoldCursor.setOnEditorActionListener(new ai((byte) 3));
        linearLayout.addView(editTextBoldCursor, n0f.o(72, 36));
    }
}
