package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnFailureListener;
import java.io.FileNotFoundException;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_bots;
public final class vpa implements lfc, fe, xrb, yrb, pna, OnFailureListener, tfc, Vector.TLDeserializer {
    public final byte a;

    public static void c(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static void d(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    @Override
    public final void a(int i, View view) {
        ((d0b) view).setColor(i);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 15:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLRPC.TL_username.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TL_bots.BotInfo.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.TL_messageRange.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.TL_channelAdminLogEvent.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.Chat.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.TL_sendAsPeer.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_sponsoredMessageReportOption.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.ChatParticipant.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final int f(View view) {
        return ((d0b) view).y;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return rna.j(recyclerView);
    }

    @Override
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 0:
                if (num.intValue() == 0) {
                    return nd6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]);
                }
                return String.valueOf(num2);
            default:
                if (num.intValue() == 0) {
                    if (num2.intValue() == 0) {
                        return nd6.M0(2131748527, null);
                    }
                    return nd6.H(',', "Stars", num2.intValue());
                }
                return String.valueOf(num2);
        }
    }

    @Override
    public final RecyclerView k(View view) {
        return ((e2b) view).a;
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        mk9.d(recyclerView);
    }

    @Override
    public final void v(ie ieVar, int i) {
        switch (this.a) {
            case 2:
                sxa.h2(new rac(6, null));
                return;
            default:
                ieVar.dismiss();
                return;
        }
    }

    public vpa(byte b) {
        this.a = b;
    }

    @Override
    public final void onFailure(Exception exc) {
    }
}
