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
public final class ns5 extends e {
    public q6a a;
    public int b;

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.U6));
        hashSet.add(Integer.valueOf(aje.X5));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.D6));
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(ki6.M0(2131751055, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 29));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        t1 t1Var = new t1(context, (byte) 12);
        t1Var.setOrientation(1);
        q6a q6aVar = new q6a(context, t1Var, this.resourceProvider, false);
        this.a = q6aVar;
        q6aVar.setFillViewport(true);
        this.a.setVerticalScrollBarEnabled(false);
        cke.h(aje.U6, this.resourceProvider, this.a);
        this.a.addView(t1Var, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.addView(this.a, nqh.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setTag(-33024);
        frameLayout2.setPadding(0, nm.M(8.0f), 0, nm.M(12.0f));
        t1Var.addView(frameLayout2, nqh.o(-1, -2));
        f73 f73Var = new f73(this, context, frameLayout2, (byte) 1);
        f73Var.setScaleType(ImageView.ScaleType.FIT_XY);
        this.a.addOnLayoutChangeListener(new em1(f73Var, (byte) 5));
        frameLayout2.addView(f73Var, nqh.e(-1, -2, 1));
        TextView textView = new TextView(context);
        cke.h(aje.X5, this.resourceProvider, textView);
        cke.X(textView, aje.A6, this.resourceProvider);
        textView.setGravity(17);
        textView.setTypeface(Typeface.MONOSPACE);
        textView.setTextSize(1, 16.0f);
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        textView.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        t1Var.addView(textView, nqh.o(-1, -2));
        TextView textView2 = new TextView(context);
        textView2.setTag(-33024);
        cke.X(textView2, aje.v6, this.resourceProvider);
        cke.G(textView2, aje.D6, this.resourceProvider);
        textView2.setTextSize(1, 14.0f);
        textView2.setLinksClickable(true);
        textView2.setClickable(true);
        textView2.setGravity(17);
        textView2.setMovementMethod(new jm((byte) 2));
        textView2.setPadding(nm.M(16.0f), nm.M(12.0f), nm.M(16.0f), nm.M(12.0f));
        t1Var.addView(textView2, nqh.o(-1, -2));
        TLRPC.EncryptedChat c1 = gj7.w1(this.currentAccount).c1(Integer.valueOf(this.b));
        if (c1 != null) {
            os5 os5Var = new os5();
            f73Var.setImageDrawable(os5Var);
            byte[] bArr = c1.key_hash;
            os5Var.a = bArr;
            if (bArr == null) {
                byte[] bArr2 = new byte[16];
                System.arraycopy(Utilities.n(c1.auth_key), 0, bArr2, 0, 16);
                os5Var.a = bArr2;
                c1.key_hash = bArr2;
            }
            os5Var.invalidateSelf();
            qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(c1.user_id));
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
            spannableStringBuilder.append((CharSequence) nm.X2(ki6.a0("EncryptionKeyDescription", null, 2131751054, str, str)));
            int indexOf = spannableStringBuilder.toString().indexOf("telegram.org");
            if (indexOf != -1) {
                spannableStringBuilder.setSpan(new j3f(ki6.M0(2131751053, null), null), indexOf, indexOf + 12, 33);
            }
            textView2.setText(spannableStringBuilder);
        }
        return this.fragmentView;
    }

    @Override
    public final q6a getScrollViewForSimpleGlass() {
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
