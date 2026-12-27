package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class dr2 extends LinearLayout {
    public final br2 a;
    public final br2 b;
    public final br2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final er2 f;

    public dr2(er2 er2Var, Context context) {
        super(context);
        this.f = er2Var;
        setOrientation(1);
        setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        br2 br2Var = new br2(er2Var, context);
        this.a = br2Var;
        br2Var.a(0);
        addView(br2Var, tzg.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        br2 br2Var2 = new br2(er2Var, context);
        this.b = br2Var2;
        br2Var2.a(1);
        addView(br2Var2, tzg.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        br2 br2Var3 = new br2(er2Var, context);
        this.c = br2Var3;
        br2Var3.a(2);
        addView(br2Var3, tzg.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, tzg.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(qo6.M0(2131747230, null).toUpperCase());
        textView.setTypeface(an.o());
        linearLayout.addView(textView, tzg.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(ord.Z(an.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(qo6.M0(2131751277, null), 6);
        editTextBoldCursor.setTypeface(an.o());
        editTextBoldCursor.addTextChangedListener(new cr2(this));
        editTextBoldCursor.setOnFocusChangeListener(new lv0(this, (byte) 3));
        editTextBoldCursor.setOnEditorActionListener(new gj((byte) 3));
        linearLayout.addView(editTextBoldCursor, tzg.o(72, 36));
    }
}
