package defpackage;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import java.util.ArrayList;
import java.util.Locale;
public final class fs7 extends gs7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final hb8 g;
    public String h;
    public Boolean i;

    public fs7() {
        ?? obj = new Object();
        obj.a = "";
        obj.b = null;
        obj.c = null;
        obj.d = null;
        obj.e = false;
        obj.f = false;
        this.g = obj;
    }

    @Override
    public final void a(Bundle bundle) {
        super.a(bundle);
        hb8 hb8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", hb8Var.a);
        bundle.putBundle("android.messagingStyleUser", hb8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", es7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", es7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    @Override
    public final void b(defpackage.c41 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs7.b(c41):void");
    }

    @Override
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(es7 es7Var) {
        di0 di0Var;
        String str = di0.b;
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            di0Var = di0.e;
        } else {
            di0Var = di0.d;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = es7Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = di0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = es7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) di0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public fs7(hb8 hb8Var) {
        if (!TextUtils.isEmpty(hb8Var.a)) {
            this.g = hb8Var;
        } else {
            te6.j("User's name must not be empty.");
            throw null;
        }
    }
}
