package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
public final class d3a implements Runnable {
    public final byte a;
    public final o3a b;
    public final boolean c;

    public d3a(o3a o3aVar, boolean z, byte b) {
        this.a = b;
        this.b = o3aVar;
        this.c = z;
    }

    @Override
    public final void run() {
        String str;
        CameraDevice cameraDevice;
        m3a m3aVar;
        Surface surface;
        byte b = this.a;
        boolean z = false;
        boolean z2 = this.c;
        switch (b) {
            case 0:
                o3a o3aVar = this.b;
                r3a r3aVar = o3aVar.j;
                if (o3aVar.P != z2) {
                    o3aVar.P = z2;
                    CameraCaptureSession cameraCaptureSession = o3aVar.A;
                    StringBuilder sb = new StringBuilder("standby torch requested: enabled=");
                    sb.append(z2);
                    sb.append(", available=");
                    m3a m3aVar2 = o3aVar.s0;
                    if (m3aVar2 != null && m3aVar2.b == k5a.b && o3a.D(m3aVar2.c)) {
                        z = true;
                    }
                    sb.append(z);
                    sb.append(", standbyId=");
                    CameraDevice cameraDevice2 = o3aVar.r0;
                    if (cameraDevice2 != null) {
                        str = cameraDevice2.getId();
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    r3aVar.b(sb.toString());
                    if (o3aVar.n0 && cameraCaptureSession != null && (cameraDevice = o3aVar.r0) != null && (m3aVar = o3aVar.s0) != null && (surface = o3aVar.u) != null) {
                        try {
                            CaptureRequest.Builder v = o3aVar.v(cameraDevice, surface, m3aVar, false, false);
                            o3aVar.C = v;
                            cameraCaptureSession.setRepeatingRequest(v.build(), o3aVar.A1, o3aVar.n);
                            return;
                        } catch (CameraAccessException | IllegalArgumentException | IllegalStateException e) {
                            r3aVar.b("standby torch request failed: " + e.getMessage());
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                o3a o3aVar2 = this.b;
                o3aVar2.O = z2;
                o3aVar2.Q = o3aVar2.G();
                o3aVar2.R = 0;
                o3aVar2.S = 0;
                r3a r3aVar2 = o3aVar2.j;
                r3aVar2.b("torch requested: enabled=" + z2 + ", available=" + o3aVar2.G() + ", cameraId=" + o3aVar2.o + ", facing=" + o3aVar2.F);
                o3aVar2.a();
                return;
        }
    }
}
