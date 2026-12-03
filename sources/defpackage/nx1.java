package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class nx1 implements nic {
    public final byte a;
    public final ChatActivityEnterView b;
    public final long c;

    public nx1(ChatActivityEnterView chatActivityEnterView, long j, byte b) {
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
                int i = ChatActivityEnterView.Y7;
                ChatActivityEnterView chatActivityEnterView = this.b;
                chatActivityEnterView.B1((TL_iv.RichMessage) obj);
                if (chatActivityEnterView.c() && num.intValue() == 0) {
                    rj.I(chatActivityEnterView.D3, j, new ky1(chatActivityEnterView), chatActivityEnterView.K4);
                    return;
                } else {
                    chatActivityEnterView.E1(bool.booleanValue(), num.intValue(), num2.intValue(), 0L, true);
                    return;
                }
            default:
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                int i2 = ChatActivityEnterView.Y7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.F0.setText((CharSequence) obj);
                if (chatActivityEnterView2.O2 != null) {
                    chatActivityEnterView2.v0();
                    return;
                } else if (chatActivityEnterView2.c() && num3.intValue() == 0) {
                    rj.I(chatActivityEnterView2.D3, j, new hy1(chatActivityEnterView2, (byte) 2), chatActivityEnterView2.K4);
                    return;
                } else {
                    chatActivityEnterView2.E1(bool2.booleanValue(), num3.intValue(), num4.intValue(), 0L, true);
                    return;
                }
        }
    }
}
