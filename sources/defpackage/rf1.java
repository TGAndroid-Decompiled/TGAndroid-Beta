package defpackage;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class rf1 extends FrameLayout implements ptb {
    public final EditTextBoldCursor a;
    public final TextView b;
    public final xf1 c;

    public rf1(xf1 xf1Var, Activity activity) {
        super(activity);
        int i;
        this.c = xf1Var;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        this.a = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 17.0f);
        uub.D(editTextBoldCursor, wtb.H6, null);
        int i2 = wtb.G6;
        uub.X(editTextBoldCursor, i2, null);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        if (qf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        editTextBoldCursor.setGravity(i | 48);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(qf6.M0(2131743287, null));
        uub.l(editTextBoldCursor, 30, i2, null);
        editTextBoldCursor.setCursorSize(pl.M(19.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 4));
        String str = xf1Var.r;
        long j = xf1Var.y;
        editTextBoldCursor.setText(str);
        editTextBoldCursor.addTextChangedListener(new b7(this, (byte) 5));
        int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i3 != 0) {
            editTextBoldCursor.setEnabled(false);
        }
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setMaxLines(1);
        textView.setLines(1);
        textView.setPadding(0, 0, 0, 0);
        textView.setSingleLine(true);
        textView.setText(xf1Var.getMessagesController().P2 + "/");
        textView.setTextSize(1, 17.0f);
        uub.X(textView, i2, null);
        textView.setGravity((qf6.a0 ? 5 : 3) | 48);
        textView.setTranslationY(-pl.M(3.0f));
        linearLayout.addView(textView, sye.q(-2, -2, 0.0f, 16, 21, 15, 0, 15));
        linearLayout.addView(editTextBoldCursor, sye.q(-2, -2, 1.0f, 16, 0, 15, 21, 15));
        addView(linearLayout, sye.e(-1, -1, 48));
        if (i3 != 0) {
            editTextBoldCursor.setAlpha(0.6f);
            textView.setAlpha(0.6f);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            this.a.setCursorColor(wtb.w0(null, wtb.G6, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
