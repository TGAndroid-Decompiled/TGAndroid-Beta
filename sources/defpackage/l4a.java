package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
public final class l4a implements Runnable {
    public final byte a;
    public final w4a b;
    public final boolean c;

    public l4a(w4a w4aVar, boolean z, byte b) {
        this.a = b;
        this.b = w4aVar;
        this.c = z;
    }

    @Override
    public final void run() {
        String str;
        CameraDevice cameraDevice;
        u4a u4aVar;
        Surface surface;
        boolean z = false;
        switch (this.a) {
            case 0:
                w4a w4aVar = this.b;
                boolean z2 = this.c;
                if (w4aVar.P != z2) {
                    w4aVar.P = z2;
                    CameraCaptureSession cameraCaptureSession = w4aVar.A;
                    z4a z4aVar = w4aVar.j;
                    StringBuilder sb = new StringBuilder("standby torch requested: enabled=");
                    sb.append(z2);
                    sb.append(", available=");
                    u4a u4aVar2 = w4aVar.t0;
                    if (u4aVar2 != null && u4aVar2.b == r6a.b && w4a.D(u4aVar2.c)) {
                        z = true;
                    }
                    sb.append(z);
                    sb.append(", standbyId=");
                    CameraDevice cameraDevice2 = w4aVar.s0;
                    if (cameraDevice2 != null) {
                        str = cameraDevice2.getId();
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    z4aVar.b(sb.toString());
                    if (w4aVar.n0 && cameraCaptureSession != null && (cameraDevice = w4aVar.s0) != null && (u4aVar = w4aVar.t0) != null && (surface = w4aVar.u) != null) {
                        try {
                            CaptureRequest.Builder v = w4aVar.v(cameraDevice, surface, u4aVar, false, false);
                            w4aVar.C = v;
                            cameraCaptureSession.setRepeatingRequest(v.build(), w4aVar.B1, w4aVar.n);
                            return;
                        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                            z4a z4aVar2 = w4aVar.j;
                            z4aVar2.b("standby torch request failed: " + e.getMessage());
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                w4a w4aVar2 = this.b;
                boolean z3 = this.c;
                w4aVar2.O = z3;
                w4aVar2.Q = w4aVar2.I();
                w4aVar2.R = 0;
                w4aVar2.S = 0;
                z4a z4aVar3 = w4aVar2.j;
                z4aVar3.b("torch requested: enabled=" + z3 + ", available=" + w4aVar2.I() + ", cameraId=" + w4aVar2.o + ", facing=" + w4aVar2.F);
                w4aVar2.a();
                return;
        }
    }
}
