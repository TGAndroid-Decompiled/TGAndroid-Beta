package defpackage;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import java.util.ArrayList;
import java.util.Locale;
public final class tw7 extends uw7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final of8 g;
    public String h;
    public Boolean i;

    public tw7() {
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
        of8 of8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", of8Var.a);
        bundle.putBundle("android.messagingStyleUser", of8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", sw7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", sw7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    @Override
    public final void b(defpackage.h51 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tw7.b(h51):void");
    }

    @Override
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(sw7 sw7Var) {
        sj0 sj0Var;
        String str = sj0.b;
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            sj0Var = sj0.e;
        } else {
            sj0Var = sj0.d;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = sw7Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = sj0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = sw7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) sj0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public tw7(of8 of8Var) {
        if (!TextUtils.isEmpty(of8Var.a)) {
            this.g = of8Var;
        } else {
            ji6.l("User's name must not be empty.");
            throw null;
        }
    }
}
