package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class dbd extends TLObject {
    public ArrayList<Integer> background_colors = new ArrayList<>();
    public int flags;
    public int h;
    public TLRPC.FileLocation location;
    public int size;
    public String type;
    public double video_start_ts;
    public int w;

    public static dbd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject dbdVar;
        switch (i) {
            case -567037804:
                dbdVar = new dbd();
                break;
            case -399391402:
                dbdVar = new TLRPC.TL_videoSize_layer127();
                break;
            case -128171716:
                dbdVar = new dbd();
                break;
            case 228623102:
                dbdVar = new dbd();
                break;
            case 1130084743:
                dbdVar = new TLRPC.TL_videoSize_layer115();
                break;
            default:
                dbdVar = null;
                break;
        }
        dbd dbdVar2 = (dbd) TLObject.TLdeserialize("VideoSize", dbdVar, inputSerializedData, i, z);
        if (dbdVar2 != null && dbdVar2.location == null) {
            dbdVar2.location = new TLRPC.TL_fileLocationUnavailable();
        }
        return dbdVar2;
    }
}
