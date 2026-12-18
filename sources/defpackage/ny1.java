package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ny1 implements vvc {
    public final byte a;
    public final ChatActivityEnterView b;
    public final long c;

    public ny1(ChatActivityEnterView chatActivityEnterView, long j, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        long j = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                float f = ChatActivityEnterView.j9;
                ChatActivityEnterView chatActivityEnterView = this.b;
                chatActivityEnterView.E1((TL_iv.RichMessage) obj);
                if (chatActivityEnterView.d() && num.intValue() == 0) {
                    ek.I(chatActivityEnterView.G3, j, new nz1(chatActivityEnterView), chatActivityEnterView.N4);
                    return;
                } else {
                    chatActivityEnterView.H1(bool.booleanValue(), num.intValue(), num2.intValue(), 0L, true);
                    return;
                }
            default:
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                float f2 = ChatActivityEnterView.j9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.I0.setText((CharSequence) obj);
                if (chatActivityEnterView2.R2 != null) {
                    chatActivityEnterView2.v0();
                    return;
                } else if (chatActivityEnterView2.d() && num3.intValue() == 0) {
                    ek.I(chatActivityEnterView2.G3, j, new kz1(chatActivityEnterView2, (byte) 2), chatActivityEnterView2.N4);
                    return;
                } else {
                    chatActivityEnterView2.H1(bool2.booleanValue(), num3.intValue(), num4.intValue(), 0L, true);
                    return;
                }
        }
    }
}
