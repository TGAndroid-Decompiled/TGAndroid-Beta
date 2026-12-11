package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mr5 extends e {
    public c6a a;
    public int b;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.a7));
        hashSet.add(Integer.valueOf(jwb.d6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.J6));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(jh6.M0(2131751091, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 29));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(context, (byte) 9);
        u1Var.setOrientation(1);
        c6a c6aVar = new c6a(context, u1Var, this.resourceProvider, false);
        this.a = c6aVar;
        c6aVar.setFillViewport(true);
        this.a.setVerticalScrollBarEnabled(false);
        hxb.h(jwb.a7, this.resourceProvider, this.a);
        this.a.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.a, b1f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setTag(-33024);
        frameLayout2.setPadding(0, am.M(8.0f), 0, am.M(12.0f));
        u1Var.addView(frameLayout2, b1f.o(-1, -2));
        p73 p73Var = new p73(this, context, frameLayout2, (byte) 1);
        p73Var.setScaleType(ImageView.ScaleType.FIT_XY);
        this.a.addOnLayoutChangeListener(new yl1(p73Var, (byte) 5));
        frameLayout2.addView(p73Var, b1f.e(-1, -2, 1));
        TextView textView = new TextView(context);
        hxb.h(jwb.d6, this.resourceProvider, textView);
        hxb.X(textView, jwb.G6, this.resourceProvider);
        textView.setGravity(17);
        textView.setTypeface(Typeface.MONOSPACE);
        textView.setTextSize(1, 16.0f);
        textView.setLineSpacing(am.M(2.0f), 1.0f);
        textView.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        u1Var.addView(textView, b1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTag(-33024);
        hxb.X(textView2, jwb.B6, this.resourceProvider);
        hxb.G(textView2, jwb.J6, this.resourceProvider);
        textView2.setTextSize(1, 14.0f);
        textView2.setLinksClickable(true);
        textView2.setClickable(true);
        textView2.setGravity(17);
        textView2.setMovementMethod(new wl((byte) 2));
        textView2.setPadding(am.M(16.0f), am.M(12.0f), am.M(16.0f), am.M(12.0f));
        u1Var.addView(textView2, b1f.o(-1, -2));
        TLRPC.EncryptedChat a1 = li7.s1(this.currentAccount).a1(Integer.valueOf(this.b));
        if (a1 != null) {
            nr5 nr5Var = new nr5();
            p73Var.setImageDrawable(nr5Var);
            byte[] bArr = a1.key_hash;
            nr5Var.a = bArr;
            if (bArr == null) {
                byte[] bArr2 = new byte[16];
                System.arraycopy(Utilities.n(a1.auth_key), 0, bArr2, 0, 16);
                nr5Var.a = bArr2;
                a1.key_hash = bArr2;
            }
            nr5Var.invalidateSelf();
            TLRPC.User X1 = li7.s1(this.currentAccount).X1(Long.valueOf(a1.user_id));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            byte[] bArr3 = a1.key_hash;
            if (bArr3.length > 16) {
                String f = Utilities.f(bArr3);
                for (int i = 0; i < 32; i++) {
                    if (i != 0) {
                        if (i % 8 == 0) {
                            spannableStringBuilder.append('\n');
                        } else if (i % 4 == 0) {
                            spannableStringBuilder.append(' ');
                        }
                    }
                    int i2 = i << 1;
                    spannableStringBuilder.append((CharSequence) f.substring(i2, i2 + 2));
                    if (i % 8 != 7) {
                        spannableStringBuilder.append(' ');
                    }
                }
            }
            textView.setText(spannableStringBuilder.toString());
            spannableStringBuilder.clear();
            String str = X1.first_name;
            spannableStringBuilder.append((CharSequence) am.V2(jh6.a0("EncryptionKeyDescription", null, 2131751090, str, str)));
            int indexOf = spannableStringBuilder.toString().indexOf("telegram.org");
            if (indexOf != -1) {
                spannableStringBuilder.setSpan(new mgc(jh6.M0(2131751089, null), null), indexOf, indexOf + 12, 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        return this.fragmentView;
    }

    @Override
    public final c6a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.b = getArguments().getInt("chat_id");
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
