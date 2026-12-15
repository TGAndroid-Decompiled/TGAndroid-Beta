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
public final class ms5 extends e {
    public m7a a;
    public int b;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.U6));
        hashSet.add(Integer.valueOf(gyb.X5));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.D6));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ki6.M0(2131751091, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 29));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u1 u1Var = new u1(context, (byte) 9);
        u1Var.setOrientation(1);
        m7a m7aVar = new m7a(context, u1Var, this.resourceProvider, false);
        this.a = m7aVar;
        m7aVar.setFillViewport(true);
        this.a.setVerticalScrollBarEnabled(false);
        izb.h(gyb.U6, this.resourceProvider, this.a);
        this.a.addView(u1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.a, l3f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setTag(-33024);
        frameLayout2.setPadding(0, bm.M(8.0f), 0, bm.M(12.0f));
        u1Var.addView(frameLayout2, l3f.o(-1, -2));
        d83 d83Var = new d83(this, context, frameLayout2, (byte) 1);
        d83Var.setScaleType(ImageView.ScaleType.FIT_XY);
        this.a.addOnLayoutChangeListener(new bm1(d83Var, (byte) 5));
        frameLayout2.addView(d83Var, l3f.e(-1, -2, 1));
        TextView textView = new TextView(context);
        izb.h(gyb.X5, this.resourceProvider, textView);
        izb.X(textView, gyb.A6, this.resourceProvider);
        textView.setGravity(17);
        textView.setTypeface(Typeface.MONOSPACE);
        textView.setTextSize(1, 16.0f);
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        textView.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        u1Var.addView(textView, l3f.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTag(-33024);
        izb.X(textView2, gyb.v6, this.resourceProvider);
        izb.G(textView2, gyb.D6, this.resourceProvider);
        textView2.setTextSize(1, 14.0f);
        textView2.setLinksClickable(true);
        textView2.setClickable(true);
        textView2.setGravity(17);
        textView2.setMovementMethod(new xl((byte) 2));
        textView2.setPadding(bm.M(16.0f), bm.M(12.0f), bm.M(16.0f), bm.M(12.0f));
        u1Var.addView(textView2, l3f.o(-1, -2));
        TLRPC.EncryptedChat a1 = oj7.s1(this.currentAccount).a1(Integer.valueOf(this.b));
        if (a1 != null) {
            ns5 ns5Var = new ns5();
            d83Var.setImageDrawable(ns5Var);
            byte[] bArr = a1.key_hash;
            ns5Var.a = bArr;
            if (bArr == null) {
                byte[] bArr2 = new byte[16];
                System.arraycopy(Utilities.n(a1.auth_key), 0, bArr2, 0, 16);
                ns5Var.a = bArr2;
                a1.key_hash = bArr2;
            }
            ns5Var.invalidateSelf();
            TLRPC.User X1 = oj7.s1(this.currentAccount).X1(Long.valueOf(a1.user_id));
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
            spannableStringBuilder.append((CharSequence) bm.V2(ki6.a0("EncryptionKeyDescription", null, 2131751090, str, str)));
            int indexOf = spannableStringBuilder.toString().indexOf("telegram.org");
            if (indexOf != -1) {
                spannableStringBuilder.setSpan(new qic(ki6.M0(2131751089, null), null), indexOf, indexOf + 12, 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        return this.fragmentView;
    }

    @Override
    public final m7a getScrollViewForSimpleGlass() {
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
