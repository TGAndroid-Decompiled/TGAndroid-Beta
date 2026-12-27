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
public final class cy5 extends e {
    public lga a;
    public int b;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.U6));
        hashSet.add(Integer.valueOf(ord.X5));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.D6));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(qo6.M0(2131751055, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 29));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(context, (byte) 9);
        t1Var.setOrientation(1);
        lga lgaVar = new lga(context, t1Var, this.resourceProvider, false);
        this.a = lgaVar;
        lgaVar.setFillViewport(true);
        this.a.setVerticalScrollBarEnabled(false);
        qsd.h(ord.U6, this.resourceProvider, this.a);
        this.a.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.a, tzg.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setTag(-33024);
        frameLayout2.setPadding(0, an.M(8.0f), 0, an.M(12.0f));
        t1Var.addView(frameLayout2, tzg.o(-1, -2));
        ba3 ba3Var = new ba3(this, context, frameLayout2, (byte) 1);
        ba3Var.setScaleType(ImageView.ScaleType.FIT_XY);
        this.a.addOnLayoutChangeListener(new pn1(ba3Var, (byte) 5));
        frameLayout2.addView(ba3Var, tzg.e(-1, -2, 1));
        TextView textView = new TextView(context);
        qsd.h(ord.X5, this.resourceProvider, textView);
        qsd.X(textView, ord.A6, this.resourceProvider);
        textView.setGravity(17);
        textView.setTypeface(Typeface.MONOSPACE);
        textView.setTextSize(1, 16.0f);
        textView.setLineSpacing(an.M(2.0f), 1.0f);
        textView.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        t1Var.addView(textView, tzg.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTag(-33024);
        qsd.X(textView2, ord.v6, this.resourceProvider);
        qsd.G(textView2, ord.D6, this.resourceProvider);
        textView2.setTextSize(1, 14.0f);
        textView2.setLinksClickable(true);
        textView2.setClickable(true);
        textView2.setGravity(17);
        textView2.setMovementMethod(new wm((byte) 2));
        textView2.setPadding(an.M(16.0f), an.M(12.0f), an.M(16.0f), an.M(12.0f));
        t1Var.addView(textView2, tzg.o(-1, -2));
        TLRPC.EncryptedChat c1 = kq7.w1(this.currentAccount).c1(Integer.valueOf(this.b));
        if (c1 != null) {
            dy5 dy5Var = new dy5();
            ba3Var.setImageDrawable(dy5Var);
            byte[] bArr = c1.key_hash;
            dy5Var.a = bArr;
            if (bArr == null) {
                byte[] bArr2 = new byte[16];
                System.arraycopy(Utilities.n(c1.auth_key), 0, bArr2, 0, 16);
                dy5Var.a = bArr2;
                c1.key_hash = bArr2;
            }
            dy5Var.invalidateSelf();
            TLRPC.User b2 = kq7.w1(this.currentAccount).b2(Long.valueOf(c1.user_id));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            byte[] bArr3 = c1.key_hash;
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
            String str = b2.first_name;
            spannableStringBuilder.append((CharSequence) an.X2(qo6.a0("EncryptionKeyDescription", null, 2131751054, str, str)));
            int indexOf = spannableStringBuilder.toString().indexOf("telegram.org");
            if (indexOf != -1) {
                spannableStringBuilder.setSpan(new rce(qo6.M0(2131751053, null), null), indexOf, indexOf + 12, 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        return this.fragmentView;
    }

    @Override
    public final lga getScrollViewForSimpleGlass() {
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
