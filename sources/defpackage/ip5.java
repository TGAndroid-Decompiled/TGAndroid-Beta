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
public final class ip5 extends e {
    public l2a a;
    public int b;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.U6));
        hashSet.add(Integer.valueOf(ave.X5));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.D6));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(rf6.M0(2131751055, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 29));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(context, (byte) 12);
        t1Var.setOrientation(1);
        l2a l2aVar = new l2a(context, t1Var, this.resourceProvider, false);
        this.a = l2aVar;
        l2aVar.setFillViewport(true);
        this.a.setVerticalScrollBarEnabled(false);
        bwe.h(ave.U6, this.resourceProvider, this.a);
        this.a.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.a, g2i.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setTag(-33024);
        frameLayout2.setPadding(0, pm.M(8.0f), 0, pm.M(12.0f));
        t1Var.addView(frameLayout2, g2i.o(-1, -2));
        q53 q53Var = new q53(this, context, frameLayout2, (byte) 1);
        q53Var.setScaleType(ImageView.ScaleType.FIT_XY);
        this.a.addOnLayoutChangeListener(new ml1(q53Var, (byte) 5));
        frameLayout2.addView(q53Var, g2i.e(-1, -2, 1));
        TextView textView = new TextView(context);
        bwe.h(ave.X5, this.resourceProvider, textView);
        bwe.X(textView, ave.A6, this.resourceProvider);
        textView.setGravity(17);
        textView.setTypeface(Typeface.MONOSPACE);
        textView.setTextSize(1, 16.0f);
        textView.setLineSpacing(pm.M(2.0f), 1.0f);
        textView.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        t1Var.addView(textView, g2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTag(-33024);
        bwe.X(textView2, ave.v6, this.resourceProvider);
        bwe.G(textView2, ave.D6, this.resourceProvider);
        textView2.setTextSize(1, 14.0f);
        textView2.setLinksClickable(true);
        textView2.setClickable(true);
        textView2.setGravity(17);
        textView2.setMovementMethod(new lm((byte) 2));
        textView2.setPadding(pm.M(16.0f), pm.M(12.0f), pm.M(16.0f), pm.M(12.0f));
        t1Var.addView(textView2, g2i.o(-1, -2));
        TLRPC.EncryptedChat c1 = gg7.w1(this.currentAccount).c1(Integer.valueOf(this.b));
        if (c1 != null) {
            jp5 jp5Var = new jp5();
            q53Var.setImageDrawable(jp5Var);
            byte[] bArr = c1.key_hash;
            jp5Var.a = bArr;
            if (bArr == null) {
                byte[] bArr2 = new byte[16];
                System.arraycopy(Utilities.n(c1.auth_key), 0, bArr2, 0, 16);
                jp5Var.a = bArr2;
                c1.key_hash = bArr2;
            }
            jp5Var.invalidateSelf();
            s8d b2 = gg7.w1(this.currentAccount).b2(Long.valueOf(c1.user_id));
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
            spannableStringBuilder.append((CharSequence) pm.X2(rf6.a0("EncryptionKeyDescription", null, 2131751054, str, str)));
            int indexOf = spannableStringBuilder.toString().indexOf("telegram.org");
            if (indexOf != -1) {
                spannableStringBuilder.setSpan(new gff(rf6.M0(2131751053, null), null), indexOf, indexOf + 12, 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        return this.fragmentView;
    }

    @Override
    public final l2a getScrollViewForSimpleGlass() {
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
