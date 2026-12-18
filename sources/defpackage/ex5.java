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
public final class ex5 extends e {
    public cfa a;
    public int b;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.U6));
        hashSet.add(Integer.valueOf(j6c.X5));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.D6));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131751091, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new xj2(this, (byte) 29));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(context, (byte) 9);
        t1Var.setOrientation(1);
        cfa cfaVar = new cfa(context, t1Var, this.resourceProvider, false);
        this.a = cfaVar;
        cfaVar.setFillViewport(true);
        this.a.setVerticalScrollBarEnabled(false);
        m7c.h(j6c.U6, this.resourceProvider, this.a);
        this.a.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.a, zdf.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setTag(-33024);
        frameLayout2.setPadding(0, cm.M(8.0f), 0, cm.M(12.0f));
        t1Var.addView(frameLayout2, zdf.o(-1, -2));
        g93 g93Var = new g93(this, context, frameLayout2, (byte) 1);
        g93Var.setScaleType(ImageView.ScaleType.FIT_XY);
        this.a.addOnLayoutChangeListener(new xm1(g93Var, (byte) 5));
        frameLayout2.addView(g93Var, zdf.e(-1, -2, 1));
        TextView textView = new TextView(context);
        m7c.h(j6c.X5, this.resourceProvider, textView);
        m7c.X(textView, j6c.A6, this.resourceProvider);
        textView.setGravity(17);
        textView.setTypeface(Typeface.MONOSPACE);
        textView.setTextSize(1, 16.0f);
        textView.setLineSpacing(cm.M(2.0f), 1.0f);
        textView.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
        t1Var.addView(textView, zdf.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTag(-33024);
        m7c.X(textView2, j6c.v6, this.resourceProvider);
        m7c.G(textView2, j6c.D6, this.resourceProvider);
        textView2.setTextSize(1, 14.0f);
        textView2.setLinksClickable(true);
        textView2.setClickable(true);
        textView2.setGravity(17);
        textView2.setMovementMethod(new yl((byte) 2));
        textView2.setPadding(cm.M(16.0f), cm.M(12.0f), cm.M(16.0f), cm.M(12.0f));
        t1Var.addView(textView2, zdf.o(-1, -2));
        TLRPC.EncryptedChat a1 = ep7.s1(this.currentAccount).a1(Integer.valueOf(this.b));
        if (a1 != null) {
            fx5 fx5Var = new fx5();
            g93Var.setImageDrawable(fx5Var);
            byte[] bArr = a1.key_hash;
            fx5Var.a = bArr;
            if (bArr == null) {
                byte[] bArr2 = new byte[16];
                System.arraycopy(Utilities.n(a1.auth_key), 0, bArr2, 0, 16);
                fx5Var.a = bArr2;
                a1.key_hash = bArr2;
            }
            fx5Var.invalidateSelf();
            TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(a1.user_id));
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
            spannableStringBuilder.append((CharSequence) cm.V2(on6.a0("EncryptionKeyDescription", null, 2131751090, str, str)));
            int indexOf = spannableStringBuilder.toString().indexOf("telegram.org");
            if (indexOf != -1) {
                spannableStringBuilder.setSpan(new frc(on6.M0(2131751089, null), null), indexOf, indexOf + 12, 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        return this.fragmentView;
    }

    @Override
    public final cfa getScrollViewForSimpleGlass() {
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
