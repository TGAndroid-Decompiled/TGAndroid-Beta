package defpackage;

import android.text.StaticLayout;
import android.widget.TextView;
public final class js extends is {
    @Override
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
