package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class jr2 extends LinearLayout {
    public final hr2 a;
    public final hr2 b;
    public final hr2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final kr2 f;

    public jr2(kr2 kr2Var, Context context) {
        super(context);
        this.f = kr2Var;
        setOrientation(1);
        setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        hr2 hr2Var = new hr2(kr2Var, context);
        this.a = hr2Var;
        hr2Var.a(0);
        addView(hr2Var, eff.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        hr2 hr2Var2 = new hr2(kr2Var, context);
        this.b = hr2Var2;
        hr2Var2.a(1);
        addView(hr2Var2, eff.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        hr2 hr2Var3 = new hr2(kr2Var, context);
        this.c = hr2Var3;
        hr2Var3.a(2);
        addView(hr2Var3, eff.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, eff.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(uo6.M0(2131747230, null).toUpperCase());
        textView.setTypeface(cn.o());
        linearLayout.addView(textView, eff.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(d7c.Z(cn.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(uo6.M0(2131751277, null), 6);
        editTextBoldCursor.setTypeface(cn.o());
        editTextBoldCursor.addTextChangedListener(new ir2(this));
        editTextBoldCursor.setOnFocusChangeListener(new pv0(this, (byte) 3));
        editTextBoldCursor.setOnEditorActionListener(new hj((byte) 3));
        linearLayout.addView(editTextBoldCursor, eff.o(72, 36));
    }
}
